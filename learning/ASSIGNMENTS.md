# OFFIC8 agent ↔ skill assignments

Source of truth: [`catalog.json`](catalog.json). Change assignments there (in GitHub); the Worker reads it
at run time. Every agent also reads the [Hub Brand Guide](hub-brand-guide.md) before producing content.

## Responsibilities

| Agent | Responsibility | Skills |
|---|---|---|
| Social Media Studio (`social`) | Images, videos and social content; runs the Facebook Pages | image, video, social-posting, audio, canvas-design, theme-factory, gemini-omni-flash-api, gemini-api-dev, writing-guidelines, facebook-page-management, sharing-and-remixing, build-story-series |
| Developer (`developer`) | Website creation and deployment (deploy = owner publishes after approval) | website, frontend-design, webapp-testing, web-design-guidelines, theme-factory, gemini-api-dev, build-story-series |
| Transcriptionist (`transcriptionist`) | Audio and speech | audio, gemini-api-dev |
| Analyst (`analyst`) | Trends and competitor research; research and fact-checking; Page results | trend-research, facebook-page-management |
| Inspector (`inspector`) | Mandatory quality checking | quality-check, writing-guidelines, web-design-guidelines, webapp-testing, social-posting, sharing-and-remixing, build-story-series |
| Business Manager (`health`, formerly Health Officer) | Online selling, marketplaces, sourcing, dropshipping, pricing, marketing | marketplace-selling, product-sourcing, dropshipping, pricing-and-profit, online-business-ph, trend-research, social-posting, facebook-page-management, sharing-and-remixing |
| Secretary (`secretary`) | Content calendar, task coordination, approval requests | social-posting, internal-comms, facebook-page-management, build-story-series |

**Expert decision:** no separate `expert` agent. Research and fact-checking stay with the Analyst, who
already judges accuracy in the Learning Center. Adding an Expert would duplicate that role.

## OFFIC8 skills (written for OFFIC8)

| Skill | File | Notes |
|---|---|---|
| IMAGE | [skills/image/SKILL.md](skills/image/SKILL.md) | method inspired by canvas-design, theme-factory, gemini-api-dev |
| VIDEO | [skills/video/SKILL.md](skills/video/SKILL.md) | method inspired by gemini-omni-flash-api |
| AUDIO | [skills/audio/SKILL.md](skills/audio/SKILL.md) | voice selection, TTS, transcription, R2 cache |
| WEBSITE | [skills/website/SKILL.md](skills/website/SKILL.md) | method inspired by frontend-design, webapp-testing, web-design-guidelines |
| SOCIAL POSTING | [skills/social-posting/SKILL.md](skills/social-posting/SKILL.md) | specs, captions, hashtags, calendars, official APIs |
| Trend research | [skills/trend-research/SKILL.md](skills/trend-research/SKILL.md) | no suitable licensed upstream skill found |
| Quality check | [skills/quality-check/SKILL.md](skills/quality-check/SKILL.md) | the Inspector's mandatory rubric |
| Facebook Page management | [skills/facebook-page-management/SKILL.md](skills/facebook-page-management/SKILL.md) | rhythm, pillars, cross-posting, reading results |
| Sharing and remixing | [skills/sharing-and-remixing/SKILL.md](skills/sharing-and-remixing/SKILL.md) | share with credit or remix; never copy |
| Marketplace selling | [skills/marketplace-selling/SKILL.md](skills/marketplace-selling/SKILL.md) | Shopee, Lazada, TikTok Shop, Facebook |
| Product sourcing | [skills/product-sourcing/SKILL.md](skills/product-sourcing/SKILL.md) | scorecard, Alibaba/1688/local, landed cost |
| Dropshipping | [skills/dropshipping/SKILL.md](skills/dropshipping/SKILL.md) | models, risks, safe tests |
| Pricing and profit | [skills/pricing-and-profit/SKILL.md](skills/pricing-and-profit/SKILL.md) | unit economics, profit_calculator |
| Online business (PH) | [skills/online-business-ph/SKILL.md](skills/online-business-ph/SKILL.md) | DTI/BIR/FDA checklist (general guidance) |
| "How we built OFFIC8" series | [skills/build-story-series/SKILL.md](skills/build-story-series/SKILL.md) | picture tutorial series, never-show list |

## Installed skill bundles (phase 1: 9 of max 10)

Installed as **digests**: OFFIC8's own short summaries of each method, with attribution. The upstream text,
scripts, fonts and example files were not copied. Each digest is pinned to the commit that was reviewed.

| Bundle | Source (pinned commit) | License (verified) | Assigned to |
|---|---|---|---|
| canvas-design | [anthropics/skills @ c82f95b](https://github.com/anthropics/skills/tree/c82f95bc9d46711013adb11f692bcd915f559ce0/skills/canvas-design) | Apache-2.0 (`LICENSE.txt` in the skill folder) | social |
| theme-factory | [anthropics/skills @ c82f95b](https://github.com/anthropics/skills/tree/c82f95bc9d46711013adb11f692bcd915f559ce0/skills/theme-factory) | Apache-2.0 (`LICENSE.txt`) | social, developer |
| frontend-design | [anthropics/skills @ c82f95b](https://github.com/anthropics/skills/tree/c82f95bc9d46711013adb11f692bcd915f559ce0/skills/frontend-design) | Apache-2.0 (`LICENSE.txt`) | developer |
| webapp-testing | [anthropics/skills @ c82f95b](https://github.com/anthropics/skills/tree/c82f95bc9d46711013adb11f692bcd915f559ce0/skills/webapp-testing) | Apache-2.0 (`LICENSE.txt`) | developer, inspector |
| internal-comms | [anthropics/skills @ c82f95b](https://github.com/anthropics/skills/tree/c82f95bc9d46711013adb11f692bcd915f559ce0/skills/internal-comms) | Apache-2.0 (`LICENSE.txt`) | secretary |
| gemini-api-dev | [google-gemini/gemini-skills @ 74ef0a6](https://github.com/google-gemini/gemini-skills/tree/74ef0a6020769b4ed583c8093179850a16ab9f2a/skills/gemini-api-dev) | Apache-2.0 (repository `LICENSE`) | social, developer, transcriptionist |
| gemini-omni-flash-api | [google-gemini/gemini-skills @ 74ef0a6](https://github.com/google-gemini/gemini-skills/tree/74ef0a6020769b4ed583c8093179850a16ab9f2a/skills/gemini-omni-flash-api) | Apache-2.0 (repository `LICENSE`) | social |
| web-design-guidelines | [vercel-labs/agent-skills @ 5a37a63](https://github.com/vercel-labs/agent-skills/tree/5a37a6329fbad3666c3207392a6a7c0110e92efb/skills/web-design-guidelines) | MIT (stated in the repository README; no LICENSE file) | developer, inspector |
| writing-guidelines | [vercel-labs/agent-skills @ 5a37a63](https://github.com/vercel-labs/agent-skills/tree/5a37a6329fbad3666c3207392a6a7c0110e92efb/skills/writing-guidelines) | MIT (README); its remote rule file is **not** fetched (license of that file not verified) | social, inspector |

The Anthropic skills come with this notice: *"provided for demonstration and educational purposes only"*.
OFFIC8 uses their methods as guidance, and the Inspector plus the owner's approval stay in control.

## Lessons (3 levels per assigned agent)

| Agent | LOW — Beginner | MEDIUM — Intermediate | HIGH — Advanced |
|---|---|---|---|
| social | [low](lessons/social/low.md) | [medium](lessons/social/medium.md) | [high](lessons/social/high.md) |
| developer | [low](lessons/developer/low.md) | [medium](lessons/developer/medium.md) | [high](lessons/developer/high.md) |
| transcriptionist | [low](lessons/transcriptionist/low.md) | [medium](lessons/transcriptionist/medium.md) | [high](lessons/transcriptionist/high.md) |
| analyst | [low](lessons/analyst/low.md) | [medium](lessons/analyst/medium.md) | [high](lessons/analyst/high.md) |
| inspector | [low](lessons/inspector/low.md) | [medium](lessons/inspector/medium.md) | [high](lessons/inspector/high.md) |
| secretary | [low](lessons/secretary/low.md) | [medium](lessons/secretary/medium.md) | [high](lessons/secretary/high.md) |
| health (Business Manager) | [low](lessons/health/low.md) | [medium](lessons/health/medium.md) | [high](lessons/health/high.md) |

Each lesson has a **Lesson**, **Key points**, an **Exercise** with pass criteria, and a **Knowledge check**.
