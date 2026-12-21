# Day 39 – Security Flaw Hunt Report

## Configuration 1 – SecurityFilterChain

| # | Flaw | Why it is dangerous | Correction | Verified? |
|---|---|---|---|---|
| 1 | | | | [ ] |
| 2 | | | | [ ] |
| 3 | | | | [ ] |

## Configuration 2 – JwtService

| # | Flaw | Why it is dangerous | Correction | Verified? |
|---|---|---|---|---|
| 1 | | | | [ ] |
| 2 | | | | [ ] |
| 3 | | | | [ ] |

## Configuration 3 – JwtFilter

| # | Flaw | Why it is dangerous | Correction | Verified? |
|---|---|---|---|---|
| 1 | | | | [ ] |
| 2 | | | | [ ] |
| 3 | | | | [ ] |

## Copilot Review

### Suggestions accepted
_Add verified suggestions._

### Suggestions rejected or modified
_Add suggestions that were incorrect, incomplete, or unsuitable, with reasons._

## Test Evidence

| Test | Expected result | Actual result | Pass? |
|---|---|---|---|
| Public endpoint without token | Accessible only if explicitly public | | [ ] |
| Protected endpoint without token | 401/unauthenticated | | [ ] |
| Protected endpoint with valid token | Allowed according to role | | [ ] |
| Expired token | Rejected | | [ ] |
| Invalid signature | Rejected | | [ ] |
| User accesses another user's resource | 403 or safe not-found response | | [ ] |
| Token value in application logs | Must not appear | | [ ] |

## Final Result
_Summarize what you learned and whether all planted flaws were found._
