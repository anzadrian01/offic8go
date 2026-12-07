---
agent: developer
level: MEDIUM
title: Design systems and performance
skills: [website]
---

# MEDIUM — Intermediate: Design systems and performance

## Lesson
**Plan before code** (frontend-design method). Write a token system: 4–6 named colours with hex values,
1–2 typefaces with roles, a type scale, a spacing unit, and a one-sentence layout idea. Check the plan
against the brief: would you produce the same thing for any other café? If yes, change it.

**Use CSS custom properties** for the tokens (`--color-accent`, `--space`) so pages stay consistent.

**Avoid template tells**: identical rounded cards with soft shadows everywhere, an all-caps label above every
heading, decorative gradients with no meaning. Spend boldness in one place.

**Performance.** Aim for under 500 KB before images. Set image width/height, use `loading="lazy"` below
the fold, compress images, avoid large web fonts (one family, two weights), no unused CSS.

**Responsive.** Use flexible layouts (grid/flex, `minmax`, `clamp()` for type); test at 360px, 768px and
1280px.

## Key points
- Token system first: colours, type, spacing, layout idea.
- CSS custom properties for tokens.
- Avoid template tells; one bold element.
- Under 500 KB before images, lazy images, few font weights.
- Test 360 / 768 / 1280 px.

## Exercise
Create a design-token plan for a café menu page (colours with hex, fonts, type scale, spacing, layout idea in one sentence, one 'bold' element) and then the CSS :root block implementing it, plus a short note on three performance choices you made.

### Pass criteria
- 4–6 named colours with hex values
- Typefaces with roles and a type scale
- One-sentence layout idea and one bold element
- Valid CSS :root custom properties matching the plan
- Three concrete performance choices

## Knowledge check
1. What do you write before any code?
   - [x] A token system and layout idea
   - [ ] The deployment script
   - [ ] The analytics tag
2. Which attribute delays loading of below-the-fold images?
   - [x] loading="lazy"
   - [ ] defer
   - [ ] async
3. Which is a common 'template tell'?
   - [x] Identical rounded cards with the same shadow everywhere
   - [ ] A clear h1
   - [ ] Readable line length
4. A good page-weight target before images is…
   - [x] Under 500 KB
   - [ ] About 5 MB
   - [ ] Size does not matter
