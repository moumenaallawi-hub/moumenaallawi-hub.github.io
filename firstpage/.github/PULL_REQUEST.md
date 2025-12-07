# Pull Request: Upgrade project to Java 21 (LTS)

This PR upgrades the project to use Java 21 (LTS) and adds a minimal Maven build configuration.

Summary of changes
- Add `pom.xml` configured for Java 21.
- Install JDK 21 and Maven on local environment (for CI ensure `actions/setup-java` uses `21`).
- Add GitHub Actions CI workflow to build with Java 21.
- Update `App.java` with a small modernization refactor and ensure UTF-8 encoding.
- Added migration progress and summary under `.github/appmod/...`.

How to test
1. Ensure Java 21 is available locally or in CI.
2. Run `mvn -DskipTests=true package` at the project root.
3. Run `mvn test` to execute unit tests.

Notes
- No external dependencies were present in `pom.xml` so no CVE fixes were required.
- If you want me to push this branch and open the PR on GitHub, provide remote repo access or run `git push --set-upstream origin appmod/java-upgrade-java-lts-20251207115356` locally.

Requested reviewers: @your-team
