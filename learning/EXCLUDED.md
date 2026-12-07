# Skills not installed: unavailable, unsuitable or license-restricted

Reviewed on 2026-12-05 against the pinned commits listed in [ASSIGNMENTS.md](ASSIGNMENTS.md).

## Unavailable
| Source | Reason |
|---|---|
| agenticskills.io/skills | The site could not be fetched from the build environment (DNS lookup failed). Its public pages describe it as a directory of skills, MCP servers and workflows, and say the listed tools are owned by their authors. It holds no licenses of its own, so each skill's license must be checked at its source repository. The four GitHub sources below were reviewed directly. Revisit in phase 2. |

## License unclear (excluded until clarified)
| Skill | Source | Reason |
|---|---|---|
| doc-coauthoring | anthropics/skills | No LICENSE file in the skill folder and no `license:` field. The repository has no top-level LICENSE. |
| writing-guidelines (remote rules) | vercel-labs/writing-guidelines | The skill fetches its rules from a separate repository whose license was not verified. The skill's method is installed as a digest, but those rules are **not** fetched. |
| brand-guidelines | anthropics/skills | Apache-2.0, but its content is Anthropic's own brand identity (colours, typography). Using another company's brand is not appropriate for OFFIC8 content. Replaced by the OFFIC8 Hub Brand Guide. |

## Unsuitable for OFFIC8 (license OK, but wrong fit)
| Skill(s) | Source | Reason |
|---|---|---|
| docx, pdf, pptx, xlsx | anthropics/skills | Already provided by OFFIC8's `create_document` tool (Claude document skills through AI Gateway). |
| algorithmic-art, slack-gif-creator | anthropics/skills | Need local code execution (p5.js / Python scripts). OFFIC8 agents do not run code. |
| web-artifacts-builder | anthropics/skills | Specific to claude.ai artifacts and a React build toolchain. |
| claude-api, mcp-builder, skill-creator, academy-guide, discernment-nudge, template | anthropics/skills | Developer/meta tooling, not content creation. |
| gemini-live-api-dev | google-gemini/gemini-skills | Real-time streaming apps. Candidate for phase 2 (live voice calls). |
| gemini-api-cli | google-gemini/gemini-skills | Shell CLI. Agents do not run shell commands. Its media knowledge is covered by gemini-api-dev. |
| deploy-to-vercel, vercel-cli-with-tokens, vercel-optimize | vercel-labs/agent-skills | OFFIC8 deploys on Cloudflare, and they need deployment tokens. |
| react-best-practices, composition-patterns, react-view-transitions, react-native-skills | vercel-labs/agent-skills | OFFIC8 sites are single HTML files, not React/Next.js apps. |
| hf-cloud-* (SageMaker, AWS, IAM, Python env) | huggingface/skills | AWS infrastructure. Not used by OFFIC8. |
| trl-training, train-sentence-transformers, huggingface-vision-trainer, huggingface-trackio, hf-mem | huggingface/skills | Model training and GPU planning. Out of scope. |
| huggingface-spaces, huggingface-gradio, huggingface-zerogpu, huggingface-lora-space-builder | huggingface/skills | Hosting on Hugging Face Spaces. OFFIC8 hosts on Cloudflare. |
| hf-cli, huggingface-datasets, huggingface-papers, transformers-js | huggingface/skills | Hub tooling and ML research. Not needed for content creation in phase 1. |

## Rules applied
- Every skill was checked for a `SKILL.md` and a license (skill-folder LICENSE, `license:` field, or repository LICENSE/README).
- Installed bundles are short digests in OFFIC8's own words, with attribution and pinned commits. No long passages were copied.
- No scripts from any bundle were installed or run.
