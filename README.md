# selenium-automation — README

Short guide: how to build and run the tests and what the important files are.

## Build & run (local)

From the project root (this folder):

Compile sources only:

```powershell
mvn -B -e clean compile
```

Compile test sources (no test execution):

```powershell
mvn -B -e test-compile
```

Run tests (executes all tests discovered under `src/test/java`):

```powershell
mvn -B -e test
```

Run a single test class by name (example):

```powershell
# run the FirstScript test class (recommended)
mvn -Dtest=FirstScript test

# or run FirstTest if you have that test class
mvn -Dtest=FirstTest test
```

Notes:
- `-B` runs Maven in batch mode (non-interactive). `-e` shows full errors.
- The Surefire plugin discovers JUnit tests under `src/test/java` by
  default. Keep tests under that directory for predictable Maven behavior.

## File conventions and why files exist

- `src/main/java` — application/main sources. This project includes a
  manual runner `test.FirstScript` (main entry point) for ad-hoc
  checks. This class is not executed by Maven Surefire; it is intended
  for quick local runs.

- `src/test/java` — test sources. Put JUnit test classes here so Maven
  Surefire will discover and execute them during `mvn test`.

- `target/` — generated build output. This folder contains compiled classes
  and test-classes produced by the Java compiler. Typical subfolders:
  - `target/classes` — compiled `.class` files for `src/main/java`.
  - `target/test-classes` — compiled `.class` files for `src/test/java`.

  These files are generated artifacts and should not be checked in to
  version control. They are included here by the build process to allow
  the JVM to load and execute the compiled bytecode.

- `.class` files are JVM bytecode and are produced from `.java` sources by
  the Java compiler. They are necessary for running the code but are
  generated automatically — edit the corresponding `.java` files instead.

## Selenium / WebDriver notes

- The tests in this repository use Selenium. Tests that create a real
  browser (e.g., `ChromeDriver`) require a matching browser binary and driver
  on the system, or a driver manager that can download the correct driver.

- If tests fail to start the browser, consider adding or using
  `io.github.bonigarcia:webdrivermanager` (WebDriverManager) as a dependency
  to automatically manage driver binaries.

## Quick troubleshooting

- If Maven cannot find tests, ensure they are in `src/test/java` and named
  following JUnit conventions (annotations or naming patterns depending on
  test framework).
- If a browser fails to start, check the browser version and driver
  compatibility, or use WebDriverManager.

## How I updated the project

- Converted header comments in Java sources to JavaDoc to make the purpose
  of each file visible in IDEs.
- Added small README files next to generated `.class` files to explain that
  these are compiled artifacts produced during the build.

If you want, I can add WebDriverManager to the `pom.xml` and update the
tests to run Chrome in headless mode for CI.

## Tests in this repo

- `test.FirstScript` — a JUnit test converted from an earlier ad-hoc
  script; it interacts with the sample web form and is suitable as a
  functional smoke test. Run it with `mvn -Dtest=FirstScript test`.

- `test.FirstTest` — a smaller smoke test (legacy/manual runner also
  exists under `src/main/java/test/FirstTest.java`). If present, run
  it with `mvn -Dtest=FirstTest test`.
