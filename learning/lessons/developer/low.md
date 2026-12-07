---
agent: developer
level: LOW
title: A clean, accessible landing page
skills: [website]
---

# LOW — Beginner: A clean, accessible landing page

## Lesson
Build **one self-contained HTML file**: inline CSS, little or no JavaScript, no external scripts.

**Structure.** `<!doctype html>`, `<html lang="en">`, a `<title>`, `<meta name="viewport">`, a meta
description. Use `header`, `main`, `section`, `footer`; exactly one `h1`; headings in order.

**Mobile first.** Body text at least 16px, line length under ~80 characters, buttons and links at least
44px tall, no horizontal scrolling at 360px width.

**Accessibility.** Text contrast at least 4.5:1, `alt` on every image, visible focus styles, labels on
form fields.

**Content.** Real copy from the owner. Unknown prices/hours → `[confirm]`.

**Deploying.** You do not deploy. Submit the HTML with `submit_for_approval` (kind `website`). After the
Inspector passes it and the owner approves, the owner publishes it to `/sites/<slug>/`.

## Key points
- One self-contained HTML file, no external scripts.
- Semantic structure, one h1, viewport + title + description.
- Mobile first: 16px text, 44px tap targets, no sideways scroll.
- Contrast 4.5:1, alt text, visible focus.
- Submit for approval; the owner publishes.

## Exercise
Write a complete single-file landing page for the café's new iced kapeng barako: hero with h1, short description, a 'Visit us' section with [confirm] placeholders for hours and address, and a call-to-action button. Then list how your page meets the mobile and accessibility rules.

### Pass criteria
- Complete HTML document with lang, title, viewport and meta description
- Exactly one h1 and ordered headings, semantic landmarks
- No external scripts; CSS inline
- Unknown facts use [confirm]
- Contrast, focus styles and alt text addressed
- Mentions submitting for approval rather than deploying

## Knowledge check
1. Minimum contrast ratio for normal body text?
   - [ ] 3:1
   - [x] 4.5:1
   - [ ] 1.5:1
2. How many h1 elements should the page have?
   - [x] One
   - [ ] One per section
   - [ ] None
3. Who publishes the page?
   - [ ] The Developer, after testing
   - [x] The owner, after approving it
   - [ ] The Inspector
4. Which is required for mobile layout?
   - [x] <meta name="viewport" ...>
   - [ ] A jQuery include
   - [ ] A fixed 1200px width
