# OFFIC8 — an office of AI agents

OFFIC8 is a web app where a team of AI agents works for you in a little animated office. You talk to
them, give them tasks, and watch them work: they sit at their desks, hand work to each other, take
coffee breaks, hold an hourly meeting, and chat about their day.

It runs entirely on **Cloudflare's free plan** (Workers, D1, R2, AI Gateway) with free-tier AI models.

- **Agents:** Secretary (coordinator), Analyst, Inspector (quality checks), Developer, Architect,
  Barista (café), Social Media, Transcriptionist and Business Manager. Requests outside an agent's role
  go to the Secretary, who assigns the right agent.
- **Real work:** chat with any agent, tasks and hand-offs between agents, files and reports, images
  and voice, an approval step before anything is published.
- **Learning Center:** skills, LOW/MEDIUM/HIGH lessons, exercises graded by the Inspector, night study.
- **Office map:** a painted office (Workspace, café/pantry, CR, Secretary's office, meeting room).
  Agents show real work (typing at their desk while on a task), follow a daily routine, act out
  scenes (a daily AI-written episode plus a scripted chatter library), improvise desk chats with
  memory, and speak in their own voices, which are made bit by bit within the free voice limit.
- **Optional:** Telegram chat with agents, Facebook Page posting, phone/voice calls, an Android
  phone app and an Android office app.

👉 **To build your own, follow [SETUP.md](SETUP.md).**

## What's in this repository
| Path | What it is |
|---|---|
| `worker.js` | The Cloudflare Worker: API, agents, tasks, voices, schedules |
| `index.html` | The office (map, chat, settings) |
| `m/`, `portable.html`, `pair.html` | Phone views (Secretary app) |
| `assets/` | Office map picture, scripted chatter library (`assets/chatter/`) |
| `learning/` | Learning Center: skills, lessons, brand guide (replace `brand-profile.md` with yours) |
| `report-engine.js` | Spreadsheet → report/PDF engine |
| `app/` | Android apps (Capacitor), built by GitHub Actions |
| `gateway/` | Optional LiteLLM gateway (older setup; the AI Gateway route doesn't need it) |
| `wrangler.toml` | Cloudflare configuration (fill in your own database id) |
| `SPRITE-PROMPTS.md` | Prompts used to make the character sprite sheets |

## Security
No keys, tokens or passwords are stored in this repository, and none should ever be committed.
Every credential goes into your Worker's **secrets** in Cloudflare, or into the app's own Settings
(stored encrypted).
