# Code quality

This document describes how our team ensures good code quality. It covers how we test our code (unit, UI and API tests with JUnit 5, TestFX, Spring Boot Test and Mockito, with coverage measured by JaCoCo), how Checkstyle, SpotBugs and Spotless keep the code consistent and catch common mistakes, how GitHub Actions runs these checks automatically on every pull request, and how pair programming and code review add additional quality control before code reaches `main`.

## Quality principles

We do not rely on a single mechanism to keep the code clean. Instead, we combine several layers that catch different kinds of problems:

1. **Tests** check that the code behaves as intended, from core logic (unit tests) to realistic user flows (UI tests) and the communication with the REST API (API tests).
2. **Static analysis and formatting** (Checkstyle, SpotBugs and Spotless) keep the code's structure and style consistent and catch common mistakes before they reach a reviewer.
3. **CI/CD checks** run Checkstyle and SpotBugs automatically on every pull request, so nothing depends on someone remembering to run them locally. Spotless is run manually as a developer-facing consistency tool to apply formatting, and is not part of Maven's automatic verify pipeline.
4. **Pair programming** applies human scrutiny while the code is being written, so faulty assumptions and unclear designs are corrected before formal testing begins.
5. **Code review** gives a second pair of eyes on everything that is merged into `main`, which helps to pick up on more obscure issues that more "technical" testing doesn't pick up on, such as logical flaws or other problems.

Together, these layers provide extensive quality assurance before code reaches `main`. Only after code is tested, consistently formatted, passes automated checks and has been reviewed and approved by a teammate, can it actually be merged.

## Testing

Testing is part of finishing a task, not a separate step done only at the end. When we fix a bug or add a feature, we use the issue's acceptance criteria as the starting point for what should be tested. In practice, this means we check that the application behaves as intended in the real workflows we care about, not only that the code compiles.

We test at three main levels: unit tests for logic, UI-based checks that exercise the application flow from a user's point of view, and API tests that check the communication between the application and the REST server.

### Unit tests

Unit tests are used for the core rules of the application: note creation and updates, user validation, authentication checks and other logic that should stay predictable over time. In our application, this is where we verify that a note starts with the expected values, that changing the title or content updates the note correctly, and that password handling behaves as expected.

This type of test is especially important because it is fast to run and gives immediate feedback when a small change breaks something fundamental. It acts as a safety net around the business logic before the app is tested in a more complete environment.

### Integration-style and UI tests

We also test the app in ways that reflect how a user interacts with it. For example, the login tests simulate entering an email and password, pressing the login button and checking whether the result is the expected screen or message. This is important because some problems only show up when multiple parts of the system are connected: a button might be enabled incorrectly, a form might not validate as expected, or the app might fail to move to the next state after a successful action.

These tests are closer to the actual user experience than isolated logic checks, and they help catch mistakes that unit tests alone would miss.

### API tests

After the implementation of the REST API, tests were written for the endpoints. We test the API from both sides. On the server side (`rest` module), the tests use Spring's `@WebMvcTest` together with `MockMvc`, which sends HTTP requests to the controller without starting a real server. On the client side (`ui` module), the tests use Mockito to mock the `HttpClient` and its responses, so they do not depend on a running server either. For each operation, we test a successful response, an error status code and an exception thrown while sending the request. Together, these tests ensure that the API behaves correctly and that the application handles both expected and unexpected responses from it.

### What we choose to test

We focus on behavior that matters to the user or to the core responsibilities of the application: creating and editing notes, logging in, validating credentials, and making sure the expected state of the app is preserved. We prefer testing outcomes over implementation details, so the tests remain useful even if the code is reorganized later.

### Running the tests

We use Maven as the main test runner. The key commands we use locally are:

- `mvn test` to run all tests in the project
- `mvn clean verify` to run the full verification flow, including test execution and coverage generation
- `mvn jacoco:report` in a module directory to create a module-specific coverage report

We also publish a coverage report through the GitHub Pages workflow, which gives us a quick way to review how much of the code is currently covered by tests.

## Testing frameworks and tools

Our testing setup is intentionally practical and lightweight. We use JUnit 5 as the main testing framework, which is the standard choice for Java-based unit tests and is already used throughout the codebase. For graphical user interaction tests, we also use TestFX, which allows us to simulate real UI actions such as typing in text fields and clicking buttons. For the REST API, we use Spring Boot Test and Mockito to test both the server and the client side.

### JUnit 5

Version used: 5.12.2.

JUnit is the foundation of our automated tests. It lets us write small, readable checks that assert the expected behavior of methods and classes. We use it for both low-level logic tests and higher-level checks around application behavior. The benefit is that these tests are easy to run repeatedly and quickly give us feedback when something changes unexpectedly.

### TestFX

Version used: 4.0.18.

TestFX is used for the parts of the program where behavior depends on the user interface. Instead of only checking internal method calls, we can simulate real UI interactions and assert that the application responds correctly. This is especially useful for login and other workflow-related tests, where the user experience is the actual requirement.

### Spring Boot Test and MockMvc

Version used: 3.5.16.

Spring Boot Test is used to test the REST API in the `rest` module. With `@WebMvcTest`, only the web layer of the application is loaded, and `MockMvc` lets us send HTTP requests to the controller and inspect the responses without starting a real server. This makes the tests fast and independent of the network setup, while still testing the endpoints the way a client would use them.

### Mockito

Version used: 5.14.2.

Mockito is used to create mock objects, which are simplified stand-ins for real dependencies whose behaviour we control in the test. We use it to test the client side of the REST API in the `ui` module, where we mock the `HttpClient` and its responses. This lets us simulate both successful responses and errors.

### JaCoCo

Version used: 0.8.15.

JaCoCo is the coverage tool we use to measure how much of the code is exercised by the tests. It is not a replacement for tests, but it helps us identify areas that are covered well and areas where more validation may be needed. This is useful both for quality assurance and for understanding which parts of the app are less protected against regressions.

### Maven Surefire and build verification

Our Maven configuration runs the test suite as part of the build. Surefire is the engine that executes the tests, while the full Maven verification flow also runs the coverage and quality checks. This means testing is not isolated from the rest of the quality process: it is part of the same development workflow that checks for build health and code quality.

### Why these tools matter

JUnit catches broken logic, TestFX catches interface-level problems, and JaCoCo shows where we may still be missing checks. Spring Boot Test and Mockito let us test both sides of the REST API in isolation, so problems in the communication between the application and the server are caught early. This gives us a realistic way to maintain confidence as the project grows, especially when several people are working on the same application.

## Quality checks around testing

Testing is supported by a broader set of checks that help keep the code readable and consistent. We run Checkstyle and SpotBugs as part of the Maven verification flow, and they work together to keep the codebase healthy before it is merged. Our repository also includes Spotless, which supports both formatting checks and can apply fixes automatically, but is not part of the Maven verification flow. These are not separate testing frameworks in the strict sense, but they are essential for quality control because they catch style problems, suspicious code patterns and formatting inconsistencies before they become more expensive to fix later.

### Checkstyle

Version used: 14.1.0.

Checkstyle ensures the code follows a shared style standard by checking it against our configured Java rules, which are based on the Google Java style guidelines. In practice, it flags things such as indentation, spacing, import order, naming consistency and other conventions that make code easier to read and review across the whole team. This is enforced through Maven during the `verify` phase, so running `mvn clean verify` or using the GitHub Actions workflow will fail the build if the code does not pass the configured rules.

### SpotBugs

Version used: 4.8.6.6.

SpotBugs looks for suspicious code patterns that may cause bugs or make the application less reliable. It checks for things such as null-handling problems, suspicious comparisons, and other common bug-prone patterns that are not always obvious during ordinary development. Because our Maven configuration sets it to fail the build on errors, it acts as a safety net that prevents weak or risky code from slipping through only because it "looks fine" at first glance.

### Spotless

Version used: 3.10.2, with Google Java Format version 1.36.1.

Spotless keeps the code formatted consistently by applying our formatter rules, including Google Java Format and the configured import order. This matters because code that looks different from one contributor to another is harder to review and easier to miss in a pull request. We can enforce this manually with commands such as `mvn spotless:check` to verify formatting and `mvn spotless:apply` to format files automatically. Since `mvn spotless:check` practically does the same as Checkstyle (`mvn clean verify`), we've mostly used Spotless for its `mvn spotless:apply` function. In that sense, and in contrast to Checkstyle and SpotBugs, Spotless was used more as a developer-facing consistency tool, but it still plays an important part in maintaining a clean shared codebase.

Because we run SpotBugs and Checkstyle checks through Maven and CI, we do not have to rely on a developer's memory alone to apply them.

## CI/CD checks

We also run automated verification in GitHub Actions through the `verify.yml` workflow. This workflow is configured to run when a pull request is opened, updated, reopened or marked ready for review, and also when changes are pushed to `main`. As described earlier in this document, it currently mainly runs Checkstyle to enforce style rules and SpotBugs to detect bug-prone code patterns, but in practice you may add various other quality assurance tools to this pipeline. One such tool is `jacoco:check`, which would cause the pipeline to fail if the code test coverage of the updated codebase falls below a certain threshold. In hindsight this would have been an excellent addition to our workflow, to properly enforce high test coverage automatically before every merge to main, but since the test coverage reports were very actively used during development to ensure as high of a test coverage as possible, it never occurred to us to make this addition to the pipeline. In short, this CI pipeline ensures that the code is checked automatically before it becomes part of the main branch, instead of relying on a developer remembering to run everything manually.

### Checks on pull requests

The workflow starts by checking out the repository and setting up Java 21, which matches our project requirements. It then installs the required JavaFX dependencies and runs the main verification command:

- `cd tonote && mvn -B --no-transfer-progress -Pheadless clean verify site site:stage`

This command is important because it runs the full Maven verification flow, which includes our tests, the static quality checks and the coverage generation. In other words, a pull request is not considered "finished" before passing all the same checks we use for general quality control.

### Branch protection and merge safety

Branch protection is not enabled on the repository, so GitHub does not technically prevent anyone from pushing directly to `main`. This is because our parent-organization does not delegate the necessary permissions to activate this feature on our repository ourselves, and does not inherently enforce it by default. If it was up to us this feature would be enabled. Instead, we rely on established work practices: all code goes through a pull request on its way to `main`, and a pull request is only merged once the CI checks have passed and another team member has reviewed and approved it. The CI checks act as an extra safety barrier, so a change is not accepted just because the code looks correct locally. This gives us a common standard and makes it harder for regressions or style problems to enter `main` unnoticed.

### Deployment

After the verification job succeeds, the workflow also publishes the generated report site as a GitHub Pages artifact. This is not the application deployment itself, but it is a useful way to make the generated test and quality report available to the team. The workflow uploads the staging site and then deploys it to GitHub Pages when the change is on `main`.

### When CI fails

If a CI run fails, we treat it as a signal that the code is not yet ready to be merged. Common reasons include failing tests, formatting problems, style violations or other issues caught by the static analysis tools. The value of this setup is that the failure happens early and in a consistent environment, so everyone sees the same result instead of relying on each person's local machine to be configured perfectly.

## Pair programming and code review

In addition to the technical tools described above, many logical flaws and structural issues are addressed early through pair programming. With one person writing code (the driver) and the other reviewing it as it is written (the navigator), faulty assumptions, misunderstood requirements and unclear designs are questioned and corrected on the spot, rather than surfacing during testing. Swapping roles regularly keeps both participants engaged, and talking through the intended behavior before writing a function often exposes edge cases that would otherwise be missed. Because defects are cheaper to fix the earlier they are found, this reduces rework and lets the test phase focus on verifying correct behavior rather than uncovering basic mistakes.

In release 3, we focused pair programming on the larger and more central parts of the release, often with a more experienced member pairing up with a less experienced one. The implementation of the REST API was done in pairs, since it affects how the whole application communicates with its data. The same applied to the user story for searching, filtering and sorting notes, which was split into three pull requests, each written in pairs. Because these features work on the same list of notes and need to behave consistently together, having a second person involved helped us keep the design coherent across the pull requests and catch edge cases, such as how a search should interact with an active filter or sort order. Smaller tasks were mostly done individually and quality-checked through code review instead.

Code review on pull requests serves the same purpose at a later stage. Since every change must go through a pull request before it is merged into `main`, at least one other person evaluates a piece of code before it becomes part of the shared codebase, whether or not it was written in a pair. After release 2, our teaching assistant pointed out that many reviews were too shallow, containing little more than "looks good". In release 3 we have worked on giving more substantial feedback, and most pull requests now receive several concrete comments on the code, tests and documentation (see [work practices](work-practices.md)). Pair programming and code review therefore complement automated testing as a form of continuous, human-driven quality control built directly into our development process.
