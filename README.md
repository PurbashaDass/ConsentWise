# ConsentWise — Member 3 (UI, MVVM, Room & Integration)

Java-only Android Studio project using XML Views, Material Components, `LiveData`, `RecyclerView`, Room 2.6.1, and a custom `Canvas` visibility graph view.

## Configuration
- **Package:** `com.consentwise.app`
- **Language:** Java 17 (no Kotlin, no Jetpack Compose)
- **Min SDK:** API 33 (Android 13+)
- **Compile / Target SDK:** API 34
- **Gradle / AGP:** Gradle 8.7 / Android Gradle Plugin 8.5.2

## Important Disclaimer About Mock Data
All data shown out of the box comes from `MockScanRepository`, which uses **synthetic fictional apps** (`com.example.cw.*`).
It does **not** perform real device scanning, does **not** read installed app lists, and does **not** claim that any mock visibility relationship is verified.
Every screen explicitly displays a banner indicating synthetic demo data.

## How to Open, Build, and Run
1. Extract this ZIP to a folder on your laptop.
2. Open **Android Studio** -> **Open** -> select the extracted `ConsentWise` folder.
3. Wait for Gradle Sync to finish (ensure **Android SDK Platform 34**, **SDK Build-Tools**, and **Platform-Tools** are installed via SDK Manager, and JDK is Android Studio's bundled JDK 17).
4. **Without a phone:** Open any layout in `app/src/main/res/layout/` and switch to **Design / Split** view to preview the screens.
5. **With a physical Android 13+ phone:**
   - Enable **Developer Options** and **USB Debugging** on the phone.
   - Connect via a data-capable USB cable and approve the RSA debugging prompt.
   - Run `adb devices` in Android Studio Terminal to confirm status is `device`.
   - Select your phone in the device selector and click **Run**.
6. **Run unit tests:** Once Gradle Sync succeeds, use Android Studio's **Build > Make Project** and **Run > Run 'All Tests'** (or the Gradle tool window).

> Packaging note: The archive intentionally does not include the binary `gradle-wrapper.jar`. Open the project through Android Studio and let it use/configure the Gradle distribution. Do not rely on `gradlew.bat` until a valid wrapper JAR has been added.

## Package Layout
- `model/` — Shared frozen data contract (`AppInfo`, `PermissionInfo`, `VisibilityStatus`, `VisibilityObservation`, `ManifestEvidence`, `GraphResult`, `AssessmentResult`, `ScanRecord`, `ScanResult`)
- `integration/` — Clean interfaces for plugging in teammates:
  - `ScannerEngine.java` (Member 1)
  - `PrivacyIntelligenceEngine.java` (Member 2)
- `database/` — Room 2.6.1 entities (`ScanEntity`, `ApplicationEntity`, `PermissionEntity`, `VisibilityCheckEntity`, `EvidenceEntity`, `AssessmentEntity`), `ConsentWiseDao`, and `AppDatabase` (no destructive migration fallback)
- `repository/` — `AppRepository`, `ScanRepository`, `MockScanRepository`, and `HistoryComparator`
- `viewmodel/` — `PrivacyViewModel` (coordinates background execution and `LiveData` states)
- `ui/` — `MainActivity`, 4 fragments (`DashboardFragment`, `AppDetailsFragment`, `GraphFragment`, `HistoryFragment`), `VisibilityGraphView` (custom `Canvas`), and `RecyclerView` adapters

## Connecting Member 1 & Member 2
1. Have Member 1 implement `com.consentwise.app.integration.ScannerEngine`.
2. Have Member 2 implement `com.consentwise.app.integration.PrivacyIntelligenceEngine`.
3. In `ScanRepository`, pass those implementations to replace `MockScanRepository` when running live scans on the shared phone.


## Review notes (before team integration)
- Demo scan IDs are generated uniquely for each run, so Room records do not overwrite earlier demo scans.
- The demo repository remains synthetic and must be replaced by the Member 1 scanner and Member 2 analysis implementation before making real-device visibility claims.
- Android Studio build verification is still required on a machine with the Android SDK and JDK 17 installed.
