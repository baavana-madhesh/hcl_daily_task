# Day 39 – AI Integration (Security)

## Objective
Review three deliberately vulnerable Spring Security/JWT examples, identify every planted flaw, fix them, and document how GitHub Copilot was used and verified.

## Workflow
1. Review each sample manually before asking Copilot.
2. Record every issue and why it matters.
3. Propose and implement a secure correction.
4. Ask Copilot for a review, but verify each suggestion independently.
5. Update `AI-USAGE.md` and `flaw-hunt-report.md`.
6. Test authentication, authorization, token expiry, and access boundaries.

## Important
The Java files in `starter-code/` are intentionally insecure training examples. **Do not use them in a real application.**
