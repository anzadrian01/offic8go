---
name: webapp-testing
description: Check that a web page actually works: load it, inspect the rendered result, then act and verify.
source: https://github.com/anthropics/skills/tree/c82f95bc9d46711013adb11f692bcd915f559ce0/skills/webapp-testing
commit: c82f95bc9d46711013adb11f692bcd915f559ce0
license: Apache-2.0
license_file: https://github.com/anthropics/skills/blob/c82f95bc9d46711013adb11f692bcd915f559ce0/skills/webapp-testing/LICENSE.txt
installed: digest (OFFIC8's own summary; upstream text not copied)
---

# webapp-testing (installed digest)

Source: [anthropics/skills › skills/webapp-testing](https://github.com/anthropics/skills/tree/c82f95bc9d46711013adb11f692bcd915f559ce0/skills/webapp-testing) · License: Apache-2.0.
Attribution: the method summarised here comes from the upstream skill above; this summary is written by OFFIC8
and is not the original text.

## Use it for
Check that a web page actually works: load it, inspect the rendered result, then act and verify.

## Key method
- Reconnaissance first: load the page, wait for it to finish, look at the rendered state (screenshot or
  DOM), then choose selectors and actions.
- Static HTML can be read directly; dynamic pages must be inspected after they render.
- Capture console errors and broken requests as part of the report.
- OFFIC8 note: the upstream helper scripts (Python/Playwright) were **not** installed and agents never run
  scripts. Agents use this as a checklist; the owner or the Developer runs real browser tests outside OFFIC8.
