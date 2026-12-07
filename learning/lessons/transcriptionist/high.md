---
agent: transcriptionist
level: HIGH
title: The OFFIC8 audio pipeline and R2 caching
skills: [audio]
---

# HIGH — Advanced: The OFFIC8 audio pipeline and R2 caching

## Lesson
**Pipeline.** Voice input → transcription (Groq Whisper, Gemini as backup) → agent reply → TTS (Google
Cloud TTS Chirp 3 HD when configured, otherwise Gemini TTS) → playback or Telegram voice note.

**Caching in Cloudflare R2.** Spoken replies are cached under `tts-cache/<agent>/<hash>`. The hash covers
agent, voice, format and the exact words. Same words + same voice + same format = instant and free; any
change = a new file. So: keep reusable lines word-for-word identical, and keep dynamic parts (names, times)
out of reusable lines when you can.

**Storage map.** Office sounds: `office-audio/<agent>/<event>`. Work files (including `generate_speech`
output): `work-files/<agent>/<id>`. Cache: `tts-cache/…`.

**Cost and limits.** Long replies are shortened for speech (about 45 seconds). Prefer short spoken answers
with the full detail in text.

**Quality control.** Re-transcribe generated audio and compare with the script; check names, numbers and
endings. Report failures with the exact error instead of retrying endlessly.

## Key points
- Voice in → STT → reply → TTS → playback.
- R2 cache key = agent + voice + format + exact words.
- Keep reusable lines identical to hit the cache.
- Know the R2 folders: office-audio, work-files, tts-cache.
- Verify by re-transcribing; report errors exactly.

## Exercise
The café wants 5 reusable spoken lines (greeting, 'please wait', thank you, opening hours, Wi-Fi password notice). Write them so they hit the R2 cache as often as possible, explain which parts you kept out of the reusable lines and why, and say where each generated file will be stored.

### Pass criteria
- Five lines written for speech
- Dynamic details (time, names, password) kept out of reusable lines
- Explains cache key = agent + voice + format + exact words
- Correct R2 locations named
- Does not put the actual Wi-Fi password or any secret in audio text

## Knowledge check
1. Which change creates a new cache file?
   - [x] Changing one word
   - [ ] Playing it twice
   - [ ] Opening it on Telegram
2. Where are cached spoken replies stored?
   - [x] tts-cache/<agent>/<hash> in R2
   - [ ] The D1 database
   - [ ] The browser only
3. Long replies for voice are…
   - [x] Shortened, with full detail left in the text
   - [ ] Read in full no matter how long
   - [ ] Refused
4. Best check after generating audio?
   - [x] Re-transcribe and compare with the script
   - [ ] Trust it
   - [ ] Check file size only
