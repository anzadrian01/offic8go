# Luci — Portable AI Secretary

**Full identity:** Lucida Sans Console  
**Product:** OFFIC8 Portable Secretary  
**Interface:** JARVIS-inspired, voice-first, tap-to-talk  
**Development branch:** `portable-ai-usb-secretary`

## Product rules

- The main OFFIC8 Worker and its production repository are not modified by this project.
- The portable Worker has its own name and deployment, but reads/writes the same OFFIC8 D1 conversations and R2 work files.
- Cloud D1 remains the source of truth for synchronized conversations. Local/offline messages must use stable UUIDs and append-only/idempotent sync; never replace a newer cloud transcript with an old USB snapshot.
- No always-on microphone, wake-word listener, or background recording. Voice starts only after the user taps the microphone.
- Never store API keys, session secrets, or Cloudflare credentials on the USB.
- The USB launcher must stop only processes that it started and recorded by PID. Never use broad `taskkill /IM` commands.
- Offline mode must visibly distinguish local model replies from cloud replies and explain which cloud tools/data are unavailable.

## Portable-AI-USB features worth adopting

The reference project is archived, so its useful ideas are adopted selectively rather than copying its installer or AnythingLLM interface.

1. **USB-first data layout:** keep local model files, Ollama runtime, Luci settings, local cache, and offline chat queue under the USB root.
2. **Model management:** list installed models, show model size/runtime, select a default, and support adding a compatible GGUF model later.
3. **One-time setup + preflight:** check USB free space, OS architecture, runtime files, model availability, writable storage, and port conflicts before launch.
4. **Portable launch/shutdown:** launch the local inference runtime and Luci bridge from the USB; record child PIDs and shut down only those child processes.
5. **Multi-model flexibility:** begin with the existing local `qwen2.5:3b` Ollama model on the Windows PC; allow compatible models to be added without hardcoding a single model.
6. **Offline-first behavior:** local chat and local files continue without internet; cloud sync, OFFIC8 agents, live news, and cloud tools queue or show unavailable until online.
7. **Move-between-computers support:** resolve paths relative to the USB drive at runtime; do not persist drive letters or host-specific absolute paths.
8. **Portable backup/export:** provide a user-triggered export of local settings and conversations, excluding secrets. Cloud D1 Time Travel and the shared R2 snapshots remain separate recovery layers.

## What is not copied

- The old launchers' broad process-name termination.
- AnythingLLM as a second chat UI: Luci should remain the single assistant interface and continue using OFFIC8 APIs.
- The old project's "uncensored" model presets or claims. Model choice must be based on device capacity, licensing, quality, and safety—not those labels.
- Automatic installer downloads without checksum/version verification.

## Runtime targets

### Android tablet
- First local model candidate: **Gemma 4 E2B**, subject to on-device runtime and performance validation.
- Candidate runtime: Android-native LiteRT-LM integration; a web page alone does not provide native local model inference.
- Tap-to-talk only. Speech recognition and speech output availability depend on Android/browser speech services and permissions.
- Cloud-connected mode uses the portable Cloudflare Worker and shared OFFIC8 history. Offline messages are queued locally and synchronized after connectivity returns.

### Windows USB
- First local model: existing Ollama `qwen2.5:3b`.
- Keep model/runtime/data on USB where practical; do not duplicate the already-installed desktop Ollama unless a dedicated portable runtime is actually required.
- Local worker bridge remains a separate local inference route and must not invoke cloud generation.
- Cloudflare AI Gateway is the online model path; LiteLLM is not the primary route.

## Delivery sequence

1. **Identity and interaction baseline:** Luci branding, tap-to-talk, spoken replies, and existing shared conversation endpoint.
2. **Shared-history verification:** confirm that a message written by Luci appears in the main Secretary and vice versa; verify attachments and agent identity.
3. **Local runtime adapter:** connect Android Gemma and Windows Ollama as separate local providers with clear model/source status.
4. **Offline queue and safe sync:** UUID message IDs, idempotency, retries, conflict-safe append, and attachment queue.
5. **USB package:** preflight, model manager, portable launcher, PID-safe shutdown, settings/export, and path portability.
6. **Security and release checks:** auth/session isolation, CORS, D1/R2 access scope, secret inventory, API smoke tests, and device benchmarks.

## Current implementation status

- [x] Isolated branch exists; main branch untouched.
- [x] Separate portable Worker configuration points at shared OFFIC8 D1/R2; no cron schedule added.
- [x] R2 conversation snapshot helper added (not yet runtime-validated).
- [x] Portable page branded Luci.
- [x] Tap-to-talk and browser speech output controls added (not yet device-tested).
- [ ] Shared-history round-trip test.
- [ ] Verify all Worker bindings, secrets, routes, and SQL schema before deployment.
- [ ] Native Android local Gemma runtime.
- [ ] Offline queue and conflict-safe sync.
- [ ] USB runtime, preflight, model manager, and PID-safe launcher.
- [ ] Android and Windows performance/security tests.

Do not describe the portable Worker, Android app, or USB package as deployed or production-ready until those checks pass.
