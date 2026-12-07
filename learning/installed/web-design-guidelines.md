---
name: web-design-guidelines
description: Audit a web page against interface guidelines and report findings tersely.
source: https://github.com/vercel-labs/agent-skills/tree/5a37a6329fbad3666c3207392a6a7c0110e92efb/skills/web-design-guidelines
commit: 5a37a6329fbad3666c3207392a6a7c0110e92efb
license: MIT (stated in the repository README; no LICENSE file present)
license_file: https://github.com/vercel-labs/agent-skills/blob/5a37a6329fbad3666c3207392a6a7c0110e92efb/README.md#license
installed: digest (OFFIC8's own summary; upstream text not copied)
---

# web-design-guidelines (installed digest)

Source: [vercel-labs/agent-skills › skills/web-design-guidelines](https://github.com/vercel-labs/agent-skills/tree/5a37a6329fbad3666c3207392a6a7c0110e92efb/skills/web-design-guidelines) · License: MIT (stated in the repository README; no LICENSE file present).
Attribution: the method summarised here comes from the upstream skill above; this summary is written by OFFIC8
and is not the original text.

## Use it for
Audit a web page against interface guidelines and report findings tersely.

## Key method
- Review against categories: accessibility (labels, alt text, semantic elements, heading order, skip link),
  focus states (always visible, never removed without replacement), forms (labels, correct input types,
  autocomplete), performance, and content.
- Report each finding as `location — problem` in short, high-signal lines.
- OFFIC8 note: the upstream bundled rule file was **not** copied. The Inspector and Developer use the
  categories above together with the Website and Quality Check skills.
