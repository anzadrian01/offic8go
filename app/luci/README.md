# Luci Android — Lucida Sans Console

This is a separate Android app target for the OFFIC8 portable Secretary. It is intentionally isolated from the existing OFFIC8 Secretary and Office APK targets.

## Current first milestone

- Separate Android application ID: `app.offic8.luci`
- App label: `Luci`
- Bundled offline-capable shell UI (no remote web page required to open the app)
- Tap-to-talk interaction using Android/browser speech services when available
- Speech output when Android speech synthesis is available
- Local IndexedDB message cache
- Configurable portable Worker endpoint
- No always-on microphone or wake-word service
- Does not install alarms, call overlays, or OFFIC8 Secretary-only native services

## Local model target

Preferred first model candidate: **Gemma 4 E2B Instruct** in LiteRT-LM `.litertlm` format. The published bundle is approximately 2.58 GB. The model must be downloaded by the user in-app (or transferred from a trusted source) into app-private storage; do not bundle multi-gigabyte model weights inside the APK.

Runtime target: Google AI Edge **LiteRT-LM Kotlin Android API**:
```kotlin
implementation("com.google.ai.edge.litertlm:litertlm-android:latest.release")
```

The Luci Model Manager now performs a native Android hardware preflight (RAM, available app storage, Android version, device and SoC identifiers). It blocks Gemma 4 E2B download unless the published 8 GB minimum RAM threshold is met. The current tablet profile supplied for development is 6 GB RAM / MediaTek Helio G99, so Gemma 4 E2B is intentionally blocked. Google's published MediaTek NPU examples list MT6989 and MT6991, not Helio G99; do not assume NPU support. The manager currently reports compatibility and links to model details; it does not download weights or run inference yet. The native LiteRT-LM inference engine and model download/resume are still future milestones. A smaller candidate is Gemma 3 1B Instruct: the LiteRT Community page reports a 529 MB dynamic-int4 QAT variant and roughly 1.0 GB CPU RSS in its Samsung S24 Ultra benchmark. This is promising for a 6 GB device but is not a performance guarantee for the Helio G99; Luci lists it as a candidate only until the exact `.litertlm` artifact, license acceptance, and real-tablet CPU test are validated. Model page: https://huggingface.co/litert-community/Gemma3-1B-IT. Before enabling any model, verify the exact tablet SoC, available storage, RAM headroom, Android version, runtime backend compatibility, and sustained thermal/performance behavior.

## Online mode

The Settings screen accepts the portable Worker base URL. Once the isolated `offic8-portable` Worker has been deployed and tested, configure its URL here. Do not embed Worker secrets or API keys in the APK. The app should authenticate using the existing OFFIC8 session flow and the shared conversation endpoints.

Cloud conversation history remains the canonical synchronized history. Offline local messages must be queued with stable UUIDs and synchronized idempotently; never overwrite newer cloud messages with an old local transcript.

## Build

The branch workflow builds a separate artifact named `luci-android-debug-apk`. This is a debug/testing APK, not a Play Store release.

1. Open GitHub Actions → Android APK.
2. Select the run for `portable-ai-usb-secretary`.
3. Download `luci-android-debug-apk`.
4. Install the APK on the Android tablet for shell/UI testing.

## Current limitations

- Model Manager UI and native hardware preflight are wired into the Luci Capacitor build; model downloads and native LiteRT-LM inference are not yet implemented.
- No background model download/resume yet.
- Offline voice recognition depends on installed Android speech services and may require network; fully offline speech recognition is not yet bundled.
- Worker URL must be configured after the portable Worker is deployed.
- Offline queue is local persistence only at this milestone; cloud conflict-safe synchronization is not yet implemented.


## Unified Files Portal (testing milestone)

Luci now includes a separate `portal.html` Files workspace, opened from the main Luci header. It has three locations:
- **Google Drive**: lists files from a folder link or the existing OFFIC8 default Drive picture folder using `GET /api/drive/files`. The current Worker reader requires a folder shared as “Anyone with the link” (Viewer is enough). This is read-only; it does not provide Google account OAuth, private Drive access, upload, move, or delete.
- **OFFIC8 Storage**: lists and uploads Secretary workspace files through `/api/work-files/secretary` in the existing OFFIC8 R2 bucket (20 MB per file).
- **Device**: shows files selected from Android's system file picker; local file access remains user-selected.

The portal reuses the Worker URL stored by Luci Settings. It is a UI/integration milestone, not a deployed Worker change. The Google Drive route's current folder listing filters out subfolders, so folder-tree navigation is not included yet.
