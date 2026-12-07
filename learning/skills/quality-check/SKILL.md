---
name: quality-check
description: The Inspector's mandatory review rubric for any content before it can be sent for the owner's approval.
owner: inspector
level: all
inspired_by: vercel-labs/agent-skills writing-guidelines and web-design-guidelines (MIT); anthropics/skills webapp-testing (Apache-2.0)
---

# QUALITY CHECK — mandatory Inspector review

Every item submitted with `submit_for_approval` is checked by the Inspector before the owner sees it.
The verdict decides whether it can move on: **pass** → Secretary prepares the approval request;
**fail** → it goes back to the creator with fixes.

## Rubric (score 0–10 overall)
1. **Accuracy** — facts, prices, dates, names, addresses. Unconfirmed facts must be marked `[confirm]`.
2. **Brand fit** — follows the Hub Brand Guide and the owner's Brand details (tone, colours, words).
3. **Clarity** — one message, a clear call to action, no confusing wording.
4. **Language** — spelling and grammar (English and Filipino/Taglish), consistent style.
5. **Platform fit** — right size, length and format for where it will go.
6. **Compliance and safety** — no false or exaggerated claims, no fake reviews, no health claims without
   support, no personal data without consent, no copyrighted material without rights, no credentials.
7. **Accessibility** — alt text for images; captions for video; for websites: contrast, headings, labels.
8. **Technical (websites)** — valid self-contained HTML, works on mobile, no external scripts or trackers
   unless approved, no forms collecting personal data without a privacy note.

## Verdict rules
- **Fail** if any of these are present: a false or unsupported claim, a credential or private data, rights
  problems, a broken or missing call to action, or an overall score below 7.
- **Pass with notes** is still a pass: list the small fixes for the owner to see.
- Be specific: `where — problem — fix`. Never rewrite the whole piece; point to what must change.
- Judge what is in front of you. If an image or video file cannot be seen, check the prompt, alt text and
  caption, and say that the media itself was not viewed.

## Severity (enforced by the server)
- **critical** — false or unsupported claim, credential or private data, rights problem, broken or missing call to action.
- **major** — accessibility blocker, platform misfit, an unconfirmed fact stated as fact.
- **minor** — style and wording.

Any **critical** or **major** issue fails the item, even if the verdict says pass.

## Output (JSON)
`{"verdict":"pass|fail","score":0-10,"issues":[{"severity":"critical|major|minor","where":"","problem":"","fix":""}],"summary":""}`
