package com.consentwise.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.consentwise.app.database.AppDatabase;
import com.consentwise.app.model.AppInfo;
import com.consentwise.app.model.ScanResult;
import com.consentwise.app.repository.HistoryComparator;
import com.consentwise.app.repository.MockScanRepository;
import com.consentwise.app.repository.ScanRepository;

import java.util.Collections;
import java.util.List;

/**
 * Coordinates background repository execution and exposes LiveData states
 * (PENDING, PARTIAL, COMPLETE, UNAVAILABLE, ERROR) to the 4 UI screens.
 */
public class PrivacyViewModel extends AndroidViewModel {

    public enum UiState {
        IDLE, PENDING, READY, ERROR
    }

    private final ScanRepository repository;
    private final MutableLiveData<UiState> uiState = new MutableLiveData<>(UiState.IDLE);
    private final MutableLiveData<ScanResult> currentScan = new MutableLiveData<>();
    private final MutableLiveData<ScanResult> previousScan = new MutableLiveData<>();
    private final MutableLiveData<String> selectedPackage = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();
    private final MutableLiveData<List<HistoryComparator.HistoryChange>> historyChanges =
            new MutableLiveData<>(Collections.emptyList());

    private boolean nextSnapshotAlternate = false;


    public PrivacyViewModel(@NonNull Application application) {
        super(application);
        this.repository = new MockScanRepository(application.getApplicationContext());
    }


    public LiveData<UiState> getUiState() { return uiState; }
    public LiveData<ScanResult> getCurrentScan() { return currentScan; }
    public LiveData<ScanResult> getPreviousScan() { return previousScan; }
    public LiveData<String> getSelectedPackage() { return selectedPackage; }
    public LiveData<String> getErrorMessage() { return errorMessage; }
    public LiveData<List<HistoryComparator.HistoryChange>> getHistoryChanges() { return historyChanges; }

    public void runDemoScan() {
        if (uiState.getValue() == UiState.PENDING) {
            return;
        }
        uiState.postValue(UiState.PENDING);

        final boolean useAlt = nextSnapshotAlternate;
        nextSnapshotAlternate = !nextSnapshotAlternate;

        AppDatabase.DATABASE_EXECUTOR.execute(() -> {
            try {
                ScanResult prev = currentScan.getValue();

                // Restore the latest saved scan if this is a fresh app session.
                if (prev == null) {
                    List<ScanResult> savedScans = repository.getSavedScans();

                    if (!savedScans.isEmpty()) {
                        prev = savedScans.get(0);
                    }
                }

                ScanResult result = repository.runDemoOrLiveScan(useAlt);

                if (prev != null) {
                    previousScan.postValue(prev);
                    historyChanges.postValue(
                            HistoryComparator.compare(prev, result)
                    );
                } else {
                    historyChanges.postValue(Collections.emptyList());
                }

                currentScan.postValue(result);

                if (selectedPackage.getValue() == null
                        && !result.getApps().isEmpty()) {
                    AppInfo first = result.getApps().get(0);
                    selectedPackage.postValue(first.getPackageName());
                }

                uiState.postValue(UiState.READY);

            } catch (Exception e) {
                errorMessage.postValue("Scan failed: " + e.getMessage());
                uiState.postValue(UiState.ERROR);
            }
        });
    }

    public void selectApp(String packageName) {
        selectedPackage.setValue(packageName);
    }
}
