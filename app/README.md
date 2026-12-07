# OFFIC8 Android app (APK wrapper)

A small Capacitor app that opens the live OFFIC8 site (`https://YOUR-WORKER.YOUR-SUBDOMAIN.workers.dev`)
in a native Android shell, with microphone permission for voice messages and 📞 call mode.
The office itself is not copied into the app: every deploy of the website reaches the app at once.

## Two apps
- **OFFIC8 Secretary** (`app.offic8.office`, artifact **offic8-debug-apk**): the phone app `/m` with the
  Secretary, in-app calls and alarms.
- **OFFIC8 Office** (`app.offic8.hq`, artifact **offic8-office-debug-apk**): the full office (map, 3D,
  all agents, settings). Its settings are in `office/capacitor.config.json`, its icon in `icons-office/`.
Both can be installed on the same phone.

## Get the APK
1. GitHub › **Actions** › **Android APK** › latest successful run (or **Run workflow** to build now).
2. Download the **offic8-debug-apk** artifact (a zip with `app-debug.apk`).
3. On the phone, open the APK and allow "install unknown apps" for your browser/file manager.

The workflow runs automatically when anything under `app/` changes on `main`.

## Notes
- This is a **debug** build (signed with a debug key) for testing. A Play Store release needs a
  release keystore stored as GitHub secrets and a signed `assembleRelease`/`bundleRelease` step.
- App id `app.offic8.office`; change it in `capacitor.config.json` before any store release.
- No secrets are in this folder. Sign-in happens on the website inside the app.
