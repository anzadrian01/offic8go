# OFFIC8 LiteLLM Gateway

This service is the shared model gateway for OFFIC8. OFFIC8 agents receive independent model assignments while LiteLLM stores provider deployments and encrypted provider credentials in PostgreSQL.

## Architecture

- Cloudflare Worker: OFFIC8 API, admin session, per-agent routing.
- LiteLLM on Cloud Run: provider/model routing and inference.
- PostgreSQL (Neon or another managed PostgreSQL): LiteLLM model registry, encrypted provider credentials, and virtual-key/spend data.
- Cloudflare D1: OFFIC8 admin password hash and agent-to-model assignments.

## Deploy LiteLLM to Cloud Run

Build and deploy this directory as a Cloud Run service. The Docker image is pinned to LiteLLM v1.112.0; upgrade it deliberately after testing a newer stable release. Set these environment variables or Secret Manager references on the Cloud Run service:

- `DATABASE_URL`: PostgreSQL connection string (Neon pooled connection string recommended).
- `LITELLM_MASTER_KEY`: a long random value beginning with `sk-`. This is the management credential; keep it private.
- `LITELLM_SALT_KEY`: a separate long random encryption key. Set it before adding provider credentials and never rotate it after credentials are saved unless you first migrate/re-encrypt them.

The config enables `store_model_in_db`. LiteLLM requires PostgreSQL for its database-backed model management API. Provider credentials submitted through OFFIC8 are stored by LiteLLM encrypted at rest using `LITELLM_SALT_KEY`.

Cloud Run must listen on port 8080. Keep the LiteLLM service private if possible. If it must accept unauthenticated network requests from the Cloudflare Worker, protect every API route with the LiteLLM master/inference keys and do not expose the admin UI publicly.

## Configure the OFFIC8 Worker

Set these Worker secrets:

- `LITELLM_BASE_URL`: the Cloud Run HTTPS service URL, without a trailing slash.
- `LITELLM_MASTER_KEY`: the same LiteLLM management key used by Cloud Run.
- `LITELLM_API_KEY`: a separate LiteLLM inference key. Until a restricted virtual key is issued, the Worker can fall back to the master key; a dedicated inference key is strongly preferred.
- `OFFIC8_ADMIN_SESSION_SECRET`: a separate long random secret used to sign OFFIC8 admin sessions.

Optional Worker variable:

- `LITELLM_MODEL`: fallback model alias used only for agents that do not yet have an explicit assignment.

Do not commit any of these values to GitHub or paste them into chat.

## First-time setup

1. Deploy LiteLLM to Cloud Run with PostgreSQL and the secrets above.
2. Deploy the OFFIC8 Worker with the Worker secrets above.
3. Open OFFIC8 → Settings → API Management.
4. On first visit, create an OFFIC8 admin password (12+ characters).
5. Add a chat model: provide a display name, provider, provider model identifier, provider API key, and select the agent(s) that should use it.
6. Use Test to verify the model. You can assign a different model to each agent or assign the same model to multiple agents.

Provider API keys are sent from the authenticated OFFIC8 Worker to LiteLLM over HTTPS. LiteLLM encrypts credentials stored in its database. The OFFIC8 browser never receives saved provider keys.

## Security notes

- Use a unique OFFIC8 admin password and protect the OFFIC8 app itself with Cloudflare Access or application authentication before exposing it publicly.
- Keep `LITELLM_MASTER_KEY`, `LITELLM_SALT_KEY`, `DATABASE_URL`, and `OFFIC8_ADMIN_SESSION_SECRET` in secret stores.
- The OFFIC8 admin session is an HttpOnly, Secure, SameSite=Strict cookie and expires after eight hours.
- LiteLLM model management endpoints are only called server-side after OFFIC8 admin authentication.
- Configure backups for PostgreSQL. Keep the salt key stable; losing it can make stored provider credentials undecryptable.
- The current OFFIC8 registry UI in this iteration is for chat models. Image, video, audio, social, and messaging integrations remain separate workflows and are not registered as LiteLLM chat models.
