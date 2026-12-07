---
agent: inspector
level: HIGH
title: Website audits and risk-based verdicts
skills: [quality-check]
---

# HIGH — Advanced: Website audits and risk-based verdicts

## Lesson
**Website submissions.** Check the HTML itself: complete document (lang, title, viewport, description),
semantic landmarks, one h1, headings in order, alt text, labels, contrast, visible focus, no external scripts
or trackers unless approved, no forms collecting personal data without a privacy note, no secrets in
comments or code, works at 360px.

**Severity.** Rank findings: critical (secrets, privacy, false claims, broken CTA) → major (accessibility
blockers, rights) → minor (style, wording). Critical or major → fail.

**Proportion.** A small social caption and a public website deserve different depth, but the fail rules are
the same.

**Be fair and consistent.** Judge against the rubric, not taste. If you would pass it from another agent,
pass it here. Explain every fail so it can be fixed in one round.

**Judging lessons.** In the Learning Center you also judge exercises: apply the lesson's pass criteria
literally and give a score and short reason.

## Key points
- Website checks: document basics, semantics, a11y, scripts, forms, secrets, mobile.
- Severity: critical → major → minor; critical/major fail.
- Same fail rules for every format.
- Rubric over taste; fixable feedback.
- Exercises judged against their pass criteria.

## Exercise
Write the review checklist you will apply to every website submission (grouped by severity), then apply it to this snippet and return the JSON verdict: <!doctype html><html><head><title>Barako</title></head><body><h2>Welcome</h2><a href="#">Order</a><img src="hero.jpg"></body></html>

### Pass criteria
- Checklist grouped as critical / major / minor
- Flags missing lang, viewport and description
- Flags missing h1, empty/broken CTA link, missing alt
- Severity-based verdict is fail
- Valid JSON in the rubric format

## Knowledge check
1. A broken call-to-action link is…
   - [x] Critical
   - [ ] Minor
   - [ ] Not an issue
2. Which belongs in 'major'?
   - [x] Missing labels on form fields
   - [ ] Slightly long sentence
   - [ ] Choice of synonym
3. Should a website and a caption have different fail rules?
   - [x] No — same fail rules, different depth
   - [ ] Yes — websites are never failed
   - [ ] Yes — captions are never failed
4. When judging an exercise you apply…
   - [x] The lesson's pass criteria
   - [ ] Your personal taste
   - [ ] The other agent's opinion
