package com.consentwise.app;

import static org.junit.Assert.assertEquals;

import com.consentwise.app.model.AppInfo;
import com.consentwise.app.model.GraphResult;
import com.consentwise.app.model.ScanRecord;
import com.consentwise.app.model.ScanResult;
import com.consentwise.app.model.VisibilityObservation;
import com.consentwise.app.model.VisibilityStatus;
import com.consentwise.app.repository.HistoryComparator;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class HistoryComparatorTest {

    @Test
    public void comparesVisibilityTransitionsAccurately() {
        ScanRecord r1 = new ScanRecord("s1", 1000L, 33, "TEST", "none", "COMPLETE", 2, 3, true);
        ScanRecord r2 = new ScanRecord("s2", 2000L, 33, "TEST", "s1", "COMPLETE", 3, 3, true);

        List<AppInfo> apps1 = Collections.singletonList(new AppInfo("a", "A", 1, "Utilities", 1000L));
        List<AppInfo> apps2 = Collections.singletonList(new AppInfo("a", "A", 2, "Utilities", 2000L));

        List<VisibilityObservation> obs1 = Arrays.asList(
                new VisibilityObservation("s1", "a", "b", VisibilityStatus.VISIBLE, "TEST", ""),
                new VisibilityObservation("s1", "a", "c", VisibilityStatus.NOT_VISIBLE, "TEST", ""),
                new VisibilityObservation("s1", "a", "d", VisibilityStatus.UNKNOWN, "TEST", "")
        );
        List<VisibilityObservation> obs2 = Arrays.asList(
                new VisibilityObservation("s2", "a", "b", VisibilityStatus.NOT_VISIBLE, "TEST", ""),
                new VisibilityObservation("s2", "a", "c", VisibilityStatus.VISIBLE, "TEST", ""),
                new VisibilityObservation("s2", "a", "d", VisibilityStatus.VISIBLE, "TEST", "")
        );

        GraphResult emptyGraph = new GraphResult(new HashMap<>(), new HashMap<>(), new HashMap<>());
        ScanResult prev = new ScanResult(r1, apps1, Collections.emptyList(), obs1, Collections.emptyList(), emptyGraph, Collections.emptyList());
        ScanResult curr = new ScanResult(r2, apps2, Collections.emptyList(), obs2, Collections.emptyList(), emptyGraph, Collections.emptyList());

        List<HistoryComparator.HistoryChange> changes = HistoryComparator.compare(prev, curr);
        assertEquals(4, changes.size());
        assertEquals(HistoryComparator.ChangeType.REMOVED_VISIBILITY, changes.get(0).getChangeType());
        assertEquals(HistoryComparator.ChangeType.NEWLY_VISIBLE, changes.get(1).getChangeType());
        assertEquals(HistoryComparator.ChangeType.NEWLY_RESOLVED, changes.get(2).getChangeType());
        assertEquals(HistoryComparator.ChangeType.VERSION_CHANGED, changes.get(3).getChangeType());
    }
}
