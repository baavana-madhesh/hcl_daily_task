# Defect / Quality Summary

## Test coverage in this assignment
| Area | Test cases |
|---|---|
| Grade calculation | 0, 49, 50, 74, 75, 100 |
| Invalid marks | -1 and 101 rejected |
| Student service | Valid save, blank-name rejection, grade lookup, missing student |
| REST controller | Create student, return grade, not-found response |

## Defects identified and handled
1. Marks outside the inclusive range 0–100 are rejected with `IllegalArgumentException`.
2. Blank student names are rejected before the repository is called.
3. Missing student IDs produce `StudentNotFoundException`, mapped to HTTP 404.
4. Valid student creation returns HTTP 201.

## Severity classification (manual review template)
No automated SonarQube findings are claimed in this package because a SonarQube server/token is not included.

| Severity | Finding | Status |
|---|---|---|
| Blocker | No known blocker identified in this small sample | Review |
| Critical | No known critical issue identified in this small sample | Review |
| Major | Validate request payloads more comprehensively (e.g. missing name/marks) before production | Improvement |
| Minor | Add API documentation and more input-validation tests | Improvement |
| Info | Consider adding a CI workflow to run tests on every push | Improvement |

Reassess this table after running an actual scanner. SonarQube severity/impact labels depend on the detected issue and quality profile.

## Test and coverage evidence
Run:
```powershell
mvn clean verify
```
Then attach:
- `target/surefire-reports/` — test execution reports
- `target/site/jacoco/` — HTML and XML coverage reports

Coverage indicates executed code, not correctness or absence of defects. A test can execute a line without checking the result meaningfully.
