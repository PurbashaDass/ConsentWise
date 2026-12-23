package com.consentwise.app.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.Nullable;

import com.consentwise.app.model.AppInfo;
import com.consentwise.app.model.VisibilityObservation;
import com.consentwise.app.model.VisibilityStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Custom Canvas View rendering non-overlapping circular nodes with directed arrowheads.
 * Graph computation stays in Member 2's layer; this view strictly renders observations.
 */
public class VisibilityGraphView extends View {

    public enum FilterMode {
        ALL, OUTGOING, INCOMING
    }

    public interface OnSelectionListener {
        void onNodeSelected(AppInfo app);
        void onEdgeSelected(VisibilityObservation observation);
    }

    private final Paint nodePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint nodeStrokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint edgePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint arrowPaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    private List<AppInfo> apps = new ArrayList<>();
    private List<VisibilityObservation> observations = new ArrayList<>();
    private final Map<String, float[]> nodePositions = new HashMap<>();
    private String selectedPackage = null;
    private FilterMode filterMode = FilterMode.ALL;
    private OnSelectionListener selectionListener;

    private float nodeRadius = 46f;

    public VisibilityGraphView(Context context) {
        super(context);
        init();
    }

    public VisibilityGraphView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public VisibilityGraphView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        nodeStrokePaint.setStyle(Paint.Style.STROKE);
        nodeStrokePaint.setStrokeWidth(5f);
        nodeStrokePaint.setColor(Color.parseColor("#1E293B"));

        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(26f);
        textPaint.setTextAlign(Paint.Align.CENTER);

        edgePaint.setStyle(Paint.Style.STROKE);
        edgePaint.setStrokeWidth(4.5f);

        arrowPaint.setStyle(Paint.Style.FILL);
    }

    public void setGraphData(List<AppInfo> apps,
                             List<VisibilityObservation> observations,
                             String selectedPackage,
                             FilterMode filterMode) {
        this.apps = apps == null ? new ArrayList<>() : apps;
        this.observations = observations == null ? new ArrayList<>() : observations;
        this.selectedPackage = selectedPackage;
        this.filterMode = filterMode == null ? FilterMode.ALL : filterMode;
        invalidate();
    }

    public void setOnSelectionListener(OnSelectionListener listener) {
        this.selectionListener = listener;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (apps.isEmpty()) return;

        int w = getWidth();
        int h = getHeight();
        float cx = w / 2f;
        float cy = h / 2f;
        float orbit = Math.max(60f, Math.min(w, h) * 0.35f);
        nodeRadius = Math.max(36f, Math.min(w, h) * 0.085f);

        nodePositions.clear();
        int count = apps.size();
        for (int i = 0; i < count; i++) {
            double angle = (2.0 * Math.PI * i / count) - (Math.PI / 2.0);
            float nx = (float) (cx + orbit * Math.cos(angle));
            float ny = (float) (cy + orbit * Math.sin(angle));
            nodePositions.put(apps.get(i).getPackageName(), new float[]{nx, ny});
        }

        // Draw directed edges first
        for (VisibilityObservation obs : observations) {
            if (!passesFilter(obs)) continue;
            float[] src = nodePositions.get(obs.getSourcePackage());
            float[] dst = nodePositions.get(obs.getTargetPackage());
            if (src == null || dst == null) continue;

            int color = colorForStatus(obs.getStatus());
            edgePaint.setColor(color);
            arrowPaint.setColor(color);
            if (obs.getStatus() == VisibilityStatus.UNKNOWN || obs.getStatus() == VisibilityStatus.NOT_CHECKED) {
                edgePaint.setStrokeWidth(3f);
            } else {
                edgePaint.setStrokeWidth(5f);
            }
            drawArrow(canvas, src[0], src[1], dst[0], dst[1], nodeRadius);
        }

        // Draw nodes on top
        for (AppInfo app : apps) {
            float[] pos = nodePositions.get(app.getPackageName());
            if (pos == null) continue;
            nodePaint.setColor(colorForCategory(app.getCategory()));
            canvas.drawCircle(pos[0], pos[1], nodeRadius, nodePaint);

            if (app.getPackageName().equals(selectedPackage)) {
                nodeStrokePaint.setColor(Color.parseColor("#0F172A"));
                nodeStrokePaint.setStrokeWidth(8f);
                canvas.drawCircle(pos[0], pos[1], nodeRadius + 4f, nodeStrokePaint);
            }

            String shortLabel = app.getLabel().replace("Demo ", "");
            canvas.drawText(shortLabel, pos[0], pos[1] + 9f, textPaint);
        }
    }

    private boolean passesFilter(VisibilityObservation obs) {
        if (filterMode == FilterMode.ALL || selectedPackage == null) return true;
        if (filterMode == FilterMode.OUTGOING) {
            return obs.getSourcePackage().equals(selectedPackage);
        }
        return obs.getTargetPackage().equals(selectedPackage);
    }

    private void drawArrow(Canvas canvas, float sx, float sy, float ex, float ey, float radius) {
        float dx = ex - sx;
        float dy = ey - sy;
        float dist = (float) Math.hypot(dx, dy);
        if (dist < radius * 2f + 10f) return;

        float ux = dx / dist;
        float uy = dy / dist;
        float startX = sx + ux * radius;
        float startY = sy + uy * radius;
        float endX = ex - ux * (radius + 6f);
        float endY = ey - uy * (radius + 6f);

        canvas.drawLine(startX, startY, endX, endY, edgePaint);

        float arrowLen = 20f;
        float arrowHalfW = 10f;
        float px = -uy;
        float py = ux;

        Path path = new Path();
        path.moveTo(endX, endY);
        path.lineTo(endX - ux * arrowLen + px * arrowHalfW, endY - uy * arrowLen + py * arrowHalfW);
        path.lineTo(endX - ux * arrowLen - px * arrowHalfW, endY - uy * arrowLen - py * arrowHalfW);
        path.close();
        canvas.drawPath(path, arrowPaint);
    }

    private int colorForStatus(VisibilityStatus status) {
        if (status == VisibilityStatus.VISIBLE) return Color.parseColor("#DC2626");
        if (status == VisibilityStatus.NOT_VISIBLE) return Color.parseColor("#64748B");
        if (status == VisibilityStatus.UNKNOWN) return Color.parseColor("#D97706");
        return Color.parseColor("#94A3B8");
    }

    private int colorForCategory(String category) {
        if (category == null) return Color.parseColor("#475569");
        String lower = category.toLowerCase();
        if (lower.contains("health")) return Color.parseColor("#991B1B");
        if (lower.contains("finance")) return Color.parseColor("#B45309");
        if (lower.contains("social")) return Color.parseColor("#1D4ED8");
        if (lower.contains("shop") || lower.contains("entertainment")) return Color.parseColor("#0F766E");
        return Color.parseColor("#334155");
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_UP) {
            float tx = event.getX();
            float ty = event.getY();

            // Check node tap first
            for (AppInfo app : apps) {
                float[] pos = nodePositions.get(app.getPackageName());
                if (pos == null) continue;
                if (Math.hypot(tx - pos[0], ty - pos[1]) <= nodeRadius + 14f) {
                    selectedPackage = app.getPackageName();
                    invalidate();
                    if (selectionListener != null) {
                        selectionListener.onNodeSelected(app);
                    }
                    performClick();
                    return true;
                }
            }

            // Check edge midpoint tap
            for (VisibilityObservation obs : observations) {
                if (!passesFilter(obs)) continue;
                float[] src = nodePositions.get(obs.getSourcePackage());
                float[] dst = nodePositions.get(obs.getTargetPackage());
                if (src == null || dst == null) continue;
                float mx = (src[0] + dst[0]) / 2f;
                float my = (src[1] + dst[1]) / 2f;
                if (Math.hypot(tx - mx, ty - my) <= 32f) {
                    if (selectionListener != null) {
                        selectionListener.onEdgeSelected(obs);
                    }
                    performClick();
                    return true;
                }
            }
        }
        return true;
    }

    @Override
    public boolean performClick() {
        return super.performClick();
    }
}
