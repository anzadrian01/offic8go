# Portable app themes

A theme is everything about the character: videos, voice, colours and buttons. One folder per theme:

```
m/themes/<id>/
  theme.json   name, character, voice (a Gemini / Chirp 3 voice name, e.g. Kore, Puck, Charon),
               colours, button icons (emoji or a file path like "icons/send.png"), mood labels, texts
  v/           greet, idle, listen, think, talk, worry videos (.mp4) + poster.jpg
  voice/       optional ready-made clips (<id>.m4a + index.json). Missing clips are made by the server
               in the theme's voice the first time and kept on the phone.
  icons/       optional button images
```

`sounds` in theme.json: `ring` (incoming in-app call) and `alarm` (wake-up), 10–15 s loops that repeat until
answered or stopped. The Android app rings with the default theme's sounds.

Add the theme to `m/themes/index.json`. The default theme ships inside the Android app.
Change `version` in theme.json when you replace its videos, so phones download the new ones.
