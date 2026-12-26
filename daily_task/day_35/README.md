# Day 35 – SonarQube (Docker-free / Windows)

This package prepares Day 35 to scan the existing Spring Boot Books API with SonarQube.
It does **not** contain a copy of your earlier Books API source code or the SonarQube server
distribution. It includes the configuration, PowerShell helpers, and evidence templates.

## Your existing project

Based on the repository structure used in earlier tasks, the Books API is expected at:

`E:\hcl_daily_task\daily_task\day_29\books-api`

If your latest Books API is in a different folder, pass that folder to the scan script.

## 1. One-time setup (no Docker)

1. Download the **SonarQube Community Build for Windows x64 ZIP** from the official
   SonarQube download page: https://www.sonarsource.com/products/sonarqube/downloads/
2. Extract it to a short path, for example `C:\Tools\sonarqube`.
3. Confirm the extracted folder contains:
   `bin\windows-x86-64\StartSonar.bat`
4. Check the server version's system requirements before starting it. SonarQube server
   Java requirements vary by release; use the JDK/JRE specified for the downloaded version.
   Do not assume the JDK used by your Spring Boot project is suitable for the server.
5. Open PowerShell in this `day_35` folder and run:

   ```powershell
   .\scripts\start-sonarqube.ps1 -SonarHome "C:\Tools\sonarqube"
   ```

6. Wait for the server to finish starting, then open http://localhost:9000.
7. On a fresh local installation, sign in with the initial credentials shown in the
   official setup instructions (commonly `admin` / `admin`) and change the password.
8. In **My Account → Security**, generate a user token. Keep it private.

To stop SonarQube, use Ctrl+C in the PowerShell window that started it, or close that
server console window after confirming the server has stopped.

## 2. Scan the Books API

Open a **new** PowerShell window. Run this from the extracted Day 35 folder:

```powershell
.\scripts\scan-books-api.ps1 `
  -ProjectPath "E:\hcl_daily_task\daily_task\day_29\books-api" `
  -ProjectKey "books-api-day35"
```

The script asks for the SonarQube token without displaying it as you type. Maven must be
installed and available as `mvn` in PATH. The project must build successfully first.

If the Books API folder is different, change only `-ProjectPath`. The script does not
overwrite your Books API files or change its database configuration.

## 3. Read the results

Open http://localhost:9000 and select `books-api-day35`.

Understand these categories:

- **Bug:** code likely to behave incorrectly.
- **Code Smell:** maintainability/readability issue; not necessarily a functional bug.
- **Vulnerability:** a security weakness with a plausible exploit path.
- **Security Hotspot:** security-sensitive code that needs human review; it is not
  automatically a confirmed vulnerability.
- **Technical Debt:** estimated effort to fix maintainability issues.
- **Quality Gate:** a pass/fail decision based on configured quality conditions.

Open each issue and read its explanation, affected line, and recommended fix. Do not
blindly accept automated suggestions.

## 4. Day 35 acceptance checklist

- [ ] SonarQube runs locally without Docker.
- [ ] Books API scan completes successfully.
- [ ] Dashboard reviewed.
- [ ] All Blocker and Critical issues reviewed and fixed (or documented with a reason).
- [ ] Top 10 issues reviewed and addressed where appropriate.
- [ ] Rescan completed after fixes.
- [ ] Quality Gate status recorded.
- [ ] Dashboard screenshot saved in `evidence/`.

**Important:** A Quality Gate may fail because of existing issues or configured conditions.
Do not claim it passed until the dashboard actually shows **Passed**.

## 5. Git commands

From your repository root:

```powershell
cd E:\hcl_daily_task
git status
git add daily_task/day_35
git commit -m "Add Day 35 SonarQube setup and scan"
git push
```

If you also edit the Books API during issue fixing, stage those changes too.

## 6. Troubleshooting

- `mvn is not recognized`: install/configure Maven or add its `bin` folder to PATH.
- `Connection refused localhost:9000`: SonarQube has not finished starting, or it failed.
  Read the server console and `logs` directory inside the SonarQube folder.
- Build fails before scan: fix the Maven build/test failure first.
- Authentication failed: generate a fresh token and rerun the scan.
- Unsupported Java version: check the downloaded SonarQube release's exact Java requirements.
- Low memory / server startup failure: close memory-heavy applications and inspect SonarQube logs.
