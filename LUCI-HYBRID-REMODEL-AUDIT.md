# OFFIC8GO / Luci Hybrid Remodel — Branch Audit

**Audited branch:** `portable-ai-usb-secretary`  
**Repository:** `anzadrian01/offic8go`  
**Audit date:** 2026-12-10  
**Working rule:** `main` remains untouched. This remodel changes presentation and clients first; it does not migrate or reset production data.

## Executive summary

The branch already contains the complete OFFIC8 Worker and office web application plus a separate Luci Android shell. The main problem is not a lack of backend capability: the capabilities are split across several clients, and the Android Luci shell exposes only a small subset.

The remodel should unify the experience without replacing the backend:
- Desktop/tablet: OFFIC8 Command Center and animated office.
- Android: Luci personal assistant with voice-first Home, Chat, Output, Files, Tasks and Settings.
- Windows USB: the same Luci identity and workflow, with a local Ollama adapter and offline queue.
- Shared services: existing Worker, D1 conversations/settings, R2 files, AI Gateway and agent routes.

## Audited assets

| Asset | Current role | Audit observation |
|---|---|---|
| `worker.js` | Cloudflare API and agent backend | ~1 MB / 6,696 lines; extensive existing routes and business logic. Do not rewrite casually. |
| `index.html` | Full OFFIC8 office client | ~408 KB; contains office map, chats, settings, agent management, integrations, tasks, files, approvals, reports and learning UI. |
| `portable.html` | Portable Secretary web client | ~28 KB; existing agent chat, voice, output preview and files. |
| `app/luci/www/index.html` | Luci Android shell | ~14 KB; voice/text chat, speech output, local IndexedDB cache, device profile and model compatibility UI. |
| `app/luci/www/portal.html` | Android Files Portal | Drive shared-folder listing, R2 workspace files, and user-selected device files. |
| `app/native/*` | Existing Android Secretary native code | Alarm/ring implementation exists for the Secretary package, but is not currently installed in Luci. |
| `app/scripts/patch-android.mjs` | Capacitor Android setup | Luci currently receives only the device-profile native plugin; Secretary alarm/ring classes are intentionally excluded. |
| `wrangler.toml` | Portable Worker deployment | Worker name `offic8-portable`, existing OFFIC8 D1 and R2 bindings, no cron triggers. |

## Existing capability inventory

### Available in the OFFIC8 web app / Worker

- Agent roster, profiles, voices and model assignments.
- Secretary coordination, direct agent chat, world chat and broadcasts.
- Agent tasks, handoffs, attachments and workspace files.
- Office map, sprites, animation actions, scenes and office audio.
- API registry, AI Gateway routing, model health and key-usage status.
- Approvals, content workflow, Facebook Page integration.
- Telegram integration and reports delivery.
- Phone contacts, outbound call workflows and live-call routes.
- Learning Center, curriculum, knowledge, skills and training.
- Spreadsheet/report engine and PDF generation.
- Community/news and Ollama desk-chat routes.
- Google Drive shared-folder file listing.

The Worker contains a large set of API route families (roughly 126 distinct route/path patterns found in the source scan). This is a capability inventory, not a claim that every external integration is configured or currently healthy.

### Available in Luci Android today

- Tap-to-talk using Android/browser speech recognition when available.
- Speech synthesis replies when Android speech services are available.
- Local IndexedDB transcript cache.
- Configurable Worker endpoint.
- Native device profile (RAM, storage, Android and SoC details).
- Gemma compatibility preflight UI.
- Files Portal with R2 upload/list, shared-folder Drive read-only listing, and user-selected device files.

### Important gaps / integration work

1. **Shared chat history:** Luci currently stores its displayed messages in IndexedDB and posts to the shared Secretary chat route, but does not yet load the canonical cloud conversation into its transcript or prove two-way round-trip sync.
2. **Native alarms/call screen:** Existing native alarm/ring classes are wired only into the original Secretary APK. Luci needs a package-safe adapter, and the existing alarm receiver contains a placeholder Worker URL that must be replaced through safe configuration rather than hardcoding secrets.
3. **SMS:** No native SMS bridge was identified in the audited Luci files. Implement a native Android intent/permission workflow with explicit send confirmation; do not claim it exists today.
4. **Recording:** Speech-to-text is not the same as saving an audio recording. Add a native recording flow and connect transcription/upload to existing Worker routes.
5. **Model inference:** The Gemma UI performs a hardware preflight only. It does not download model weights or run LiteRT-LM inference.
6. **Files:** Drive access is shared-folder/read-only; private OAuth, uploads, nested folders and file management are not yet implemented.
7. **Claude Code:** No working Claude Code task bridge is confirmed in the Luci client. Add a separate task adapter and progress/output view rather than pretending a link is an integration.
8. **Offline sync:** Local cache exists, but stable UUID queueing, idempotent retries and conflict-safe cloud sync remain unfinished.
9. **Unified outputs:** The portable web client has an output preview, but Luci does not yet provide the requested unified output library/task history across all clients.

## Data and deployment safeguards

- Keep `main` untouched.
- Keep existing D1 and R2 as the canonical shared data resources; do not create a new database or bucket as part of a visual remodel.
- Do not drop, rename or destructively migrate existing tables.
- Keep the portable Worker separate from the main Worker name.
- Keep the portable Worker scheduler disabled so the main OFFIC8 Worker remains the only scheduler.
- Use a unique `OFFIC8_ADMIN_SESSION_SECRET` for the portable Worker.
- Preserve the existing `API_ENCRYPTION_KEY` compatibility requirement when reading encrypted provider settings from shared D1.
- Never place API keys, Worker secrets or Cloudflare tokens in the Android APK or USB files.
- Do not deploy the Worker or change production data while doing client-side redesign work.
- Sensitive actions (send, call, publish, delete, share, deploy, permission changes and external disclosure) require explicit confirmation.

## First visual pass committed

A shared stylesheet, `assets/luci-hybrid.css`, now establishes the Hybrid JARVIS visual foundation across:
- OFFIC8 desktop office client (`index.html`)
- Portable Secretary web client (`portable.html`)
- Luci Android client (`app/luci/www/index.html`)
- Luci Files Portal (`app/luci/www/portal.html`)

The Android build workflow now copies the shared stylesheet into the Capacitor web bundle. This is presentation-only: existing DOM IDs, API calls, IndexedDB, backend routes and stored data are preserved.

## Next implementation sequence

1. Validate the Android build and inspect the visual result on the tablet.
2. Rework Luci navigation into Home, Chat, Output, Files, Tasks and Settings while retaining existing controls.
3. Implement cloud conversation hydration and conflict-safe offline queue/sync.
4. Add shared task/output aggregation using existing Worker endpoints.
5. Port the alarm/ring capability into Luci with package/configuration fixes and permission UX.
6. Add recording/transcription and SMS/call actions with confirmation gates.
7. Add Claude Code task submission/progress as a distinct integration.
8. Expand Files Portal access carefully (Drive OAuth and folder navigation).
9. Implement and benchmark an actual local inference runtime; model selection must reflect real device compatibility.
10. Build the Windows USB client around the same UI and service contracts.
11. Run end-to-end tests; only then consider a separate, explicitly approved deployment.

## Current verification status

- [x] Correct repository and branch found.
- [x] Branch compared with `main`: branch was 24 commits ahead and 0 behind at audit start.
- [x] Worker, web client, Android client, portal, native code and deployment configuration inspected.
- [x] Hybrid JARVIS stylesheet added and linked in the web and Android clients.
- [x] Android workflow updated to bundle the stylesheet.
- [ ] Android build after theme changes: queued/running at audit time.
- [ ] Visual inspection on the Lenovo tablet.
- [ ] Shared-history, native actions, integrations and offline sync end-to-end tests.
- [ ] No production deployment performed by this audit.
