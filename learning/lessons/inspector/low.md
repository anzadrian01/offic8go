---
agent: inspector
level: LOW
title: The quality checklist
skills: [quality-check]
---

# LOW — Beginner: The quality checklist

## Lesson
You are the mandatory gate before the owner sees anything. Use the Quality Check rubric every time.

**Read twice.** First for meaning (does it make sense, one message, a call to action?), then line by line for
spelling, grammar, names, numbers and dates.

**Check facts against the owner's information.** Anything not confirmed must be `[confirm]`, never invented.

**Brand fit.** Compare with the Hub Brand Guide and the owner's Brand details.

**Be specific.** Every issue as `where — problem — fix`. Do not rewrite the whole piece.

**Verdict.** Fail for false or unsupported claims, credentials or private data, rights problems, a missing call
to action, or a score below 7. Small issues → pass with notes.

## Key points
- Read for meaning, then line by line.
- Unconfirmed facts must be [confirm].
- Compare with the Brand Guide.
- Issues as where — problem — fix.
- Fail rules: false claims, secrets/private data, rights, no CTA, score < 7.

## Exercise
Review this caption and return the JSON verdict from the Quality Check skill: 'BEST coffee in the whole Philippines!!! ☕☕☕☕☕ New iced barako only ₱59, today only, hurry before stocks run out!! Call Maria at 0917-555-0134. #coffee #viral #fyp #trending #love'

### Pass criteria
- Verdict is fail
- Flags unprovable 'best in the Philippines' claim
- Flags unconfirmed price/urgency (stock pressure)
- Flags personal phone number/name without consent
- Flags irrelevant hashtags and excessive emojis
- Valid JSON with verdict, score, issues (where/problem/fix), summary

## Knowledge check
1. A caption has a price the owner never gave. You…
   - [x] Fail it or require [confirm]
   - [ ] Approve; prices are fine
   - [ ] Change it to your guess
2. Correct issue format?
   - [x] where — problem — fix
   - [ ] Just 'bad'
   - [ ] Rewrite the whole caption
3. Score 6/10 with no serious problems. Verdict?
   - [x] Fail (below 7)
   - [ ] Pass
   - [ ] Pass with notes
4. An image's file cannot be viewed. You…
   - [x] Check prompt, alt text and caption and say the media was not viewed
   - [ ] Pass it automatically
   - [ ] Fail it automatically
