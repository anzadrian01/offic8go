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

The native inference layer is the next implementation milestone. The current shell does not yet run Gemma locally. Before enabling model download, verify the actual tablet SoC, available storage, RAM headroom, Android version, runtime backend compatibility, and sustained thermal/performance behavior. Do not assume MediaTek NPU acceleration is available just because LiteRT-LM supports some MediaTek NPU configurations.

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

- Native LiteRT-LM engine and model manager not yet wired into Capacitor.
- No background model download/resume yet.
- Offline voice recognition depends on installed Android speech services and may require network; fully offline speech recognition is not yet bundled.
- Worker URL must be configured after the portable Worker is deployed.
- Offline queue is local persistence only at this milestone; cloud conflict-safe synchronization is not yet implemented.
