# toNote

### Repository and contents

This repository contains group gr2601's project delivery for IT1910: **toNote**, a
desktop note-taking application built with JavaFX.

It is structured into five modules:

- **config**: Contains project-wide configuration, such as the Checkstyle rules used to enforce code style
- **core**: Contains the core domain classes (`Note`, `NoteList`, `User`) and the application's logic
- **persistence**: Handles saving and loading notes to and from file
- **ui**: Contains the user interface code
- **coverage-report**: Contains the JaCoCo test coverage

The file structure is as shown in the diagram under "File structure".

**Eclipse Che link:** [Open in Eclipse Che](https://che.iaas.ntnu.no/#https://git.ntnu.no/IT1901-2026-groups/gr2601.git?new)

### Instructions

- Before running anything, move into the toNote directory (`cd tonote`) and build the project with `mvn clean install`.
  - NOTE: MacOS users may find issues with the TestFX library. By running the tests in headless mode this issue is resolved. `mvn clean install -Pheadless`
- Once the build completes, switch to the ui directory (`cd ui`) and launch the application by running `mvn javafx:run`.
  - Alternatively, to avoid running two commands you can run the application directly from `/tonote` by running `mvn -pl ui javafx:run`
- All tests in the project can be executed from the toNote directory using `mvn test`.
- After running `mvn test`, you can run `mvn jacoco:report` from a module's directory to produce individual module test coverage reports. These test coverage reports can be found at `tonote/{module}/target/site/jacoco/index.html`.
  - For example, the core test coverage report can be found at `tonote/core/target/site/jacoco/index.html`.
- For an aggregated test coverage report, you may run `mvn clean verify` from the toNote directory. This report can be found at `tonote/coverage-report/target/site/jacoco-aggregate/index.html`.
- The project's live aggregated test coverage results can be found [here](https://pages.git.ntnu.no/IT1901-2026-groups/gr2601/).

### Requirements

| Name  | Version   |
| ----- | --------- |
| Java  | 21.0.12.1 |
| Maven | 3.9.16    |

### Dependencies (non-transitive)

| Name        | Version  |
| ----------- | -------- |
| JavaFX      | 21       |
| TestFX      | 4.0.18   |
| JUnit       | 5.12.2   |
| JaCoCo      | 0.8.15   |
| Checkstyle  | 14.1.0   |
| Spotless    | 3.10.2   |
| SpotBugs    | 4.8.6.6  |
| SQLite JDBC | 3.53.4.0 |
| Gson        | 2.14.0   |
| Spring Boot | 3.5.16   |
| Mockito     | 5.14.2   |

The transitive dependency trees per module can be printed by running `mvn dependency:tree` in the `tonote` directory.

### File structure

```
└── tonote
    ├── config
    │   ├── checkstyle: google_checks.xml
    │   └── spotbugs: exclude.xml
    ├── core
    │   └── src
    │       ├── main
    │       │   └── java
    │       │       ├── core: Note, NoteList & User
    │       │       ├── dtos: PinRequest & UserAuthRequest
    │       │       └── security: PasswordAuthentication
    │       └── test
    │           └── java
    │               ├── core
    │               └── security
    │                   - Testfiles for core and security
    ├── coverage-report
    │   - Aggregated JaCoCo test coverage report
    ├── persistence
    │   └── src
    │       ├── main
    │       │   ├── java
    │       │   │   ├── db: SqliteHandler
    │       │   │   └── persistence: Note-, Pins- & UserPersistenceHandler
    │       │   └── resources
    │       │       └── db: schema.sql & seed.sql
    │       └── test
    │           └── java
    │               └── persistence
    │                   - Testfiles for db and persistence
    ├── rest
    │   └── src
    │       ├── main
    │       │   └── java
    │       │       └── rest: ToNoteApplication & ToNoteController
    │       └── test
    │           └── java
    │               └── rest
    │                   - Testfiles for the REST API
    ├── src
    │   └── site: site.xml
    └── ui
        └── src
            ├── main
            │   ├── java
            │   │   ├── dataaccess: ToNoteAccess, DirectToNoteAccess & RemoteToNoteAccess
            │   │   └── ui: App, SuperController, Main-, Login-, Register-, Note-,
            │   │           SortFilterPopup- & UserPopupController
            │   └── resources
            │       └── ui
            │           - FXML and CSS files
            └── test
                └── java
                    ├── dataaccess
                    └── ui
                        - Testfiles for data access and the controllers
```
