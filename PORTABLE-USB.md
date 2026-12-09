# OFFIC8 Portable Secretary — USB build

This branch is the isolated build target for the portable Secretary. It uses the current OFFIC8 Worker API and the existing OFFIC8 data resources, while deploying under a separate Worker name.

## Architecture

- Worker name: `offic8-portable`
- Main database: existing D1 database `offic8`
- File storage: existing R2 bucket `offic8`
- Scheduler: disabled in this Worker; the main OFFIC8 Worker remains the only scheduler.
- Secretary chat: uses the same `offic8_conversations` and `offic8_messages` records as the main office.
- Portable chat page: `/portable.html`

The portable page selects the Secretary's `direct:secretary` conversation and sends messages to the same `/api/chat/secretary` route. It does not create a second history or a separate portable-only thread.

## Backups

After a portable chat or attachment request, the Worker checks the last portable backup timestamp. If at least 24 hours have passed, it writes a dated snapshot of shared `direct` and `app` conversation records to:

`portable-backups/<timestamp>/`

Each conversation gets its own JSON file, plus a manifest. The backup deliberately excludes API keys and other secrets. Attachments continue to live in the shared `work-files/` R2 namespace; the conversation snapshot preserves their references.

The live D1 database remains the source of truth. Keep Cloudflare D1 Time Travel enabled as an additional point-in-time recovery layer. R2 snapshots are supplementary exports, not a replacement for D1 recovery.

## Cloudflare deployment

Create a new Workers Builds project from this repository:

- Repository: `anzadrian01/offic8go`
- Production branch: `portable-ai-usb-secretary`
- Worker name is read from this branch's `wrangler.toml`: `offic8-portable`
- Build command: leave blank
- Deploy command: `npx wrangler deploy`

The branch binds to the production OFFIC8 D1 database and R2 bucket. Do not deploy this branch under the existing `offic8` Worker name.

### Secrets

Add required values in the new Worker's Cloudflare dashboard settings. Never put them in this repository or on the USB.

- `OFFIC8_ADMIN_SESSION_SECRET`: use a new, unique random secret for this Worker. The admin password hash is already shared through D1; a separate session-signing secret keeps sessions isolated by Worker.
- `API_ENCRYPTION_KEY`: use the exact same value as the main OFFIC8 Worker so encrypted provider credentials already stored in D1 can be read.
- `CF_AIG_TOKEN`: use the same Cloudflare AI Gateway authentication token if the existing gateway configuration requires it.

Copy other provider or integration secrets only when the portable Worker needs that feature. Do not copy unused secrets.

## USB runtime (next phase)

The USB launcher and local Ollama runtime are separate from the Cloudflare Worker. The intended local model is `qwen2.5:3b`; cloud mode uses the existing OFFIC8 model registry and Cloudflare AI Gateway. Offline mode must clearly show when cloud-only tools, current cloud data, or cloud generation are unavailable.

The original Portable-AI-USB repository is used as a reference for USB folder layout and portable Ollama storage only. Its broad process-kill launch scripts are not copied: the OFFIC8 launcher must stop only processes that it started itself.
