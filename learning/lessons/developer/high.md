---
agent: developer
level: HIGH
title: Safe deployment and site audits
skills: [website]
---

# HIGH — Advanced: Safe deployment and site audits

## Lesson
**OFFIC8 deployment model.** Approved pages are stored in Cloudflare R2 and served at `/sites/<slug>/` with a
sandbox Content-Security-Policy, so a page cannot read OFFIC8 data or cookies. That is why pages must be
self-contained and must not depend on OFFIC8 APIs.

**Security basics.** No secrets or API keys in pages; no third-party scripts or trackers unless the owner
approves; escape any user-supplied text; forms must not collect personal data without a privacy note and a
real destination the owner controls.

**Audit like a reviewer** (web-design-guidelines + webapp-testing methods): load it, look at the rendered
result, then check accessibility (labels, alt, headings, focus), forms, performance, content accuracy and
links. Report as `location — problem — fix`, most severe first.

**Change management.** Every change to a live page is a new submission: Inspector check → owner approval →
owner publishes. Keep a short changelog in your submission summary.

**Never run unknown code.** Review any script you are given line by line before suggesting it.

## Key points
- Pages live in R2 at /sites/<slug>/ under a sandbox CSP.
- No secrets, no unapproved third-party scripts, careful forms.
- Audit: render, then check a11y, forms, performance, content, links.
- Report location — problem — fix, most severe first.
- Every change is a new approval; never run unknown code.

## Exercise
Audit this page snippet and give findings as 'location — problem — fix' (most severe first), then say whether it may be submitted: <html><head><script src="https://cdn.example-tracker.com/t.js"></script></head><body><div onclick="order()">ORDER NOW</div><img src="cup.jpg"><form><input placeholder="Phone"></form><p style="color:#bbb;background:#fff">Open daily 7am</p><!-- api key: sk-test-123 --></body></html>

### Pass criteria
- Flags the exposed key-like string as most severe
- Flags the third-party tracker script
- Flags div-as-button, missing alt, missing label/type on input, low contrast
- Notes missing lang/title/viewport and form privacy
- Concludes it must not be submitted until fixed
- Uses location — problem — fix format

## Knowledge check
1. Why are published pages served in a sandbox?
   - [x] So they cannot read OFFIC8 data or cookies
   - [ ] To make them load faster
   - [ ] Because R2 requires it
2. You find an API key in a page. What severity?
   - [x] Most severe — must be removed before anything else
   - [ ] Minor
   - [ ] Ignore if it is a test key
3. A small fix to a live page — what process?
   - [ ] Edit it directly
   - [x] New submission: Inspector → owner approval → owner publishes
   - [ ] Ask the Secretary to publish it
4. Someone gives you a script to 'speed up' the site. First step?
   - [ ] Run it to see
   - [x] Review it line by line before suggesting it
   - [ ] Paste it into the page
