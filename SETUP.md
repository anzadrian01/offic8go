# Set up your own OFFIC8

This guide takes you from an empty Cloudflare account to a working office. Everything here uses
Cloudflare's **free plan**. It does not cover creating accounts or obtaining API keys. Wherever a
key is needed, you add **your own** value under the name shown.

**You need:** a Cloudflare account (free), a GitHub account, and your own keys for the AI providers
you want to use (for example Groq and Google Gemini).

---

## 1. Copy this repository
Fork it, or create a new repository from it, under your own GitHub account. Keep it **private** if
you plan to edit anything personal (such as your brand profile).

## 2. Put your own names in the files
| File | Change |
|---|---|
| `wrangler.toml` | `database_id` → your D1 database id (step 3). Change `name = "offic8"` if you want a different Worker name. |
| `learning/brand-profile.md` | Fill in your own brand, or leave it and paste your brand later in the app. |
| `worker.js` → `APK_REPO` | `YOUR_GITHUB_USER/YOUR_REPO` (only needed for the Android apps, step 9). |
| `app/` and `.github/workflows/android-apk.yml` | Replace `YOUR-WORKER.YOUR-SUBDOMAIN.workers.dev` with your Worker's address (only for the Android apps). |

## 3. Create the database and the storage bucket (Cloudflare dashboard)
1. **Storage & Databases › D1 › Create database** named `offic8`. Copy its **database ID** into
   `wrangler.toml` (`database_id`). You don't need to create any tables: the Worker creates them
   itself on first use.
2. **Storage & Databases › R2 › Create bucket** named `offic8`. It holds voice clips, uploaded files,
   the office map and published pages.

If you use other names, change `database_name` / `bucket_name` in `wrangler.toml` to match.

## 4. Deploy the Worker
**Option A: from GitHub (recommended, deploys on every push)**
1. **Workers & Pages › Create › Import a repository** and pick your repository.
2. Build command: *(leave empty)*. Deploy command: `npx wrangler deploy`.
3. Production branch: `main`.

**Option B: from your computer**
```
npm install -g wrangler
wrangler login
wrangler deploy
```

What `wrangler.toml` sets up for you:
- The Worker (`worker.js`) answers `/api/*` and `/download/*`. Every other file (the office page,
  map, chatter library, learning files) is served as **static assets**, which are free and unlimited.
- Bindings: `DB` (D1), `BUCKET` (R2), `ASSETS` (static files), `LIVE_CALL` (a Durable Object for live
  phone calls, using the SQLite class that works on the free plan).
- Two schedules (cron triggers): night study every 15 minutes from 00:00 to 05:45 Philippine time, and a
  job every minute (scheduled calls, office voices, the daily office episode). Change the times in
  `[triggers]` for your own time zone. The app's clock-based features use Philippine time
  (`Asia/Manila`) in `worker.js` and `index.html`; search for `Asia/Manila` to change it.

After the first deploy your office is at `https://<worker-name>.<your-subdomain>.workers.dev`.

## 5. Set up Cloudflare AI Gateway
OFFIC8 sends all AI requests (chat, images, speech, transcription) through **Cloudflare AI Gateway**.
1. **AI › AI Gateway › Create gateway**. Turn on **authentication** for it.
2. Add your AI providers' keys in the gateway's **Provider keys**, under the alias `default`.
   An agent can have its own keys under another alias; see Settings › API Management in the app.
3. Note your **Account ID** and the **gateway name**. You enter them in the app in step 7.

## 6. Add the Worker's secrets
In **Workers & Pages › your Worker › Settings › Variables and Secrets**, add these as **Secrets**
(encrypted). Use your own values. Never put them in the repository.

**Required**
| Name | Used for |
|---|---|
| `OFFIC8_ADMIN_SESSION_SECRET` | Signing the admin sign-in session (a long random value of your choice) |
| `API_ENCRYPTION_KEY` | Encrypting keys saved in the app's settings (a long random value of your choice) |
| `CF_AIG_TOKEN` | Your AI Gateway's authentication token |

**Optional (each one switches on a feature)**
| Name(s) | Feature |
|---|---|
| `TAVILY_API_KEY` | Web research for the agents' night study (Learning Center) |
| `GEMINI_API_KEY` | Live voice calls (Gemini Live) |
| `GOOGLE_TTS_API_KEY`, `TTS_LANGUAGE` (variable, e.g. `en-US`) | Google Cloud voices instead of Gemini voices (a much larger daily voice allowance) |
| `TELEGRAM_BOT_TOKEN` | Chatting with your agents on Telegram (then finish in Settings › Telegram) |
| `FACEBOOK_PAGE_ID`, `FACEBOOK_PAGE_TOKEN`, `FACEBOOK_USER_TOKEN`, `FACEBOOK_AUTOMATION_PAGE_ID`, `FACEBOOK_AUTOMATION_PAGE_TOKEN`, `FACEBOOK_GRAPH_VERSION` (variable) | Posting to your Facebook Page (always after your approval) |
| `TWILIO_ACCOUNT_SID`, `TWILIO_AUTH_TOKEN`, `TWILIO_FROM_NUMBER`, `OWNER_PHONE_NUMBER` | Real phone calls from the Secretary (paid service; optional) |
| `OFFIC8_GO_PIN` | PIN for pairing the phone app (or set it on `/pair`) |
| `LITELLM_BASE_URL`, `LITELLM_API_KEY`, `LITELLM_MASTER_KEY` | Only if you use the optional LiteLLM gateway in `gateway/` instead of AI Gateway |

Redeploy (or wait for the next push) after adding secrets.

## 7. First start in the app
1. Open your office and go to **⚙ Settings**. Create your **admin password** (first visit only).
2. **🔑 API Management:**
   - Choose the **Cloudflare AI Gateway** route and enter your **Account ID** and **gateway name**.
   - Register the models you want (chat, image, speech, video) from your providers and check that they
     respond.
   - **Assign a chat model to every agent.** Agents without a model can't reply. Give speech (voice)
     models too if you want them to talk.
3. **👤 Agents Bio:** adjust each agent's bio, personality and voice. **🧑‍💼 Team roster:** add, rename or
   switch off agents.
4. **🎓 Agent Learning Center:** paste your brand details (they override `learning/brand-profile.md`) and
   switch night study on or off.
5. Talk to the **Secretary** first. She coordinates everyone else.

## 8. The office map
- A painted office is built in (`assets/office-map.webp`). To use your own picture, go to
  **🗺 Office Map Upload** (Settings). Then use the **Office Editor** to trace rooms, walkable floor, seats
  and desks, and press **Save**.
- Office life (routine, hourly meeting, CR breaks, desk chats, scenes) runs while the office is open on
  screen. **🔊 Office audio** has mute, volume and the "Office chatter" switch.
- The scripted chatter library is in `assets/chatter/*_chatter.json` (work, social and visitor scenes,
  each with a time window and location). Edit or add scenes there. Changes load automatically within
  about 10 minutes of a deploy, and new lines get voices bit by bit.
- Character sprite sheets: **🧍 Character Animations** (prompts in `SPRITE-PROMPTS.md`).

## 9. Android apps (optional)
GitHub Actions (`.github/workflows/android-apk.yml`) builds two debug APKs whenever `app/` changes:
the Secretary phone app and the full office app. Before using it:
1. Replace `YOUR-WORKER.YOUR-SUBDOMAIN.workers.dev` everywhere in `app/` and in the workflow.
2. Set `APK_REPO` in `worker.js` to your repository (`user/repo`). Only builds from that repository's
   `main` branch may publish to your `/download/secretary.apk` and `/download/office.apk` links.
   This uses GitHub's signed build token, so no key is stored.
3. Download the APKs from the workflow run, or from those links.

## 10. Free-plan limits (what to watch)
| Service | Free allowance | Resets |
|---|---|---|
| Worker requests | 100,000 a day (static files don't count) | 00:00 UTC |
| D1 | 5 million rows read, 100,000 rows written a day; 5 GB storage | 00:00 UTC |
| R2 | 10 GB storage; 1 million writes and 10 million reads a month | monthly |
| Gemini voices (without a Google Cloud TTS key) | about 100 clips a day | midnight Pacific time |

With one screen open 8 hours a day, the office itself uses roughly 5% of the Worker requests and
1–3% of D1. On the free plan nothing is ever billed: a service that reaches its limit stops until
the reset. Your AI providers' own free limits (requests or tokens a day) are usually reached first.
The office spends at most 80 voice clips a day and keeps the rest of the Gemini allowance for calls.

## 11. Updating
Push to `main` (Option A redeploys by itself) or run `wrangler deploy`. Database tables are created
and updated by the Worker automatically. A safe way to try changes first is a second Worker on a
separate branch with its own D1 database and R2 bucket.
