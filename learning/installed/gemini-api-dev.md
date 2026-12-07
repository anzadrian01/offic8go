---
name: gemini-api-dev
description: Know what Gemini models can do for text, images, speech, transcription and video.
source: https://github.com/google-gemini/gemini-skills/tree/74ef0a6020769b4ed583c8093179850a16ab9f2a/skills/gemini-api-dev
commit: 74ef0a6020769b4ed583c8093179850a16ab9f2a
license: Apache-2.0
license_file: https://github.com/google-gemini/gemini-skills/blob/74ef0a6020769b4ed583c8093179850a16ab9f2a/LICENSE
installed: digest (OFFIC8's own summary; upstream text not copied)
---

# gemini-api-dev (installed digest)

Source: [google-gemini/gemini-skills › skills/gemini-api-dev](https://github.com/google-gemini/gemini-skills/tree/74ef0a6020769b4ed583c8093179850a16ab9f2a/skills/gemini-api-dev) · License: Apache-2.0.
Attribution: the method summarised here comes from the upstream skill above; this summary is written by OFFIC8
and is not the original text.

## Use it for
Know what Gemini models can do for text, images, speech, transcription and video.

## Key method
- Gemini offers separate model families for chat, image generation/editing, text-to-speech (single and
  multi-speaker, prebuilt voices), speech-to-text, video generation and embeddings.
- Model names change often: use the models assigned in OFFIC8 Settings › API Management rather than names
  remembered from training.
- Image models support conversational editing (generate, then ask for a change).
- TTS takes a style instruction plus the text; voices are chosen by name (OFFIC8 stores each agent's voice).
- OFFIC8 note: agents do not call the Gemini API directly or handle keys; they use `generate_image`,
  `generate_speech` and `generate_video`, which go through the Cloudflare AI Gateway. The upstream code
  samples were **not** installed.
