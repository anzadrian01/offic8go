---
name: gemini-omni-flash-api
description: Plan generated video clips: text-to-video, first-frame-to-video, transitions and extensions.
source: https://github.com/google-gemini/gemini-skills/tree/74ef0a6020769b4ed583c8093179850a16ab9f2a/skills/gemini-omni-flash-api
commit: 74ef0a6020769b4ed583c8093179850a16ab9f2a
license: Apache-2.0
license_file: https://github.com/google-gemini/gemini-skills/blob/74ef0a6020769b4ed583c8093179850a16ab9f2a/LICENSE
installed: digest (OFFIC8's own summary; upstream text not copied)
---

# gemini-omni-flash-api (installed digest)

Source: [google-gemini/gemini-skills › skills/gemini-omni-flash-api](https://github.com/google-gemini/gemini-skills/tree/74ef0a6020769b4ed583c8093179850a16ab9f2a/skills/gemini-omni-flash-api) · License: Apache-2.0.
Attribution: the method summarised here comes from the upstream skill above; this summary is written by OFFIC8
and is not the original text.

## Use it for
Plan generated video clips: text-to-video, first-frame-to-video, transitions and extensions.

## Key method
- Generated clips are short (a few seconds to ~15 s); longer videos are built from several clips or extensions.
- Pick the workflow: text-to-video, start from a first frame (keeps the look consistent), first-and-last
  frame transitions, extensions, or edits guided by reference images.
- Choose aspect ratio (16:9 or 9:16) and resolution up front; vertical for Reels/TikTok.
- Some video-upload features are region-restricted.
- OFFIC8 note: the upstream Python scripts were **not** installed. Agents use `generate_video` when a video
  model is assigned; otherwise they deliver prompts and shot lists.
