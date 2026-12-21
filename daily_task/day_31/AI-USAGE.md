# Day 39 – AI Usage Log

## Objective
Review AI-generated Spring Security configurations and verify security recommendations.

## AI Tool
GitHub Copilot

## Files Reviewed
- `starter-code/Config1SecurityConfig.java`
- `starter-code/Config2JwtService.java`
- `starter-code/Config3JwtFilter.java`

## Prompt Used
Review this Spring Security/JWT code as a security engineer. Identify authentication vulnerabilities, authorization vulnerabilities, JWT weaknesses, secret-management issues, CSRF/CORS concerns, and missing ownership checks. For every issue, explain the risk and recommend a correction. Do not modify the code; provide a review only.

## Copilot Suggestions
_Add suggestions here._

## My Verification
_For each suggestion, record whether it is correct, why, and what change was made._

## Verification Checklist
- [ ] All planted flaws identified
- [ ] Corrections reviewed and applied
- [ ] Application starts successfully
- [ ] Authentication tested
- [ ] Authorization tested
- [ ] JWT signature validation tested
- [ ] JWT expiry tested
- [ ] Tokens are not written to logs
- [ ] Resource ownership checks tested
