### Repository and contents
This repository contains group gr2601's project delivery for IT1910: **ToNote**, a
desktop note-taking application built with JavaFX.

It is structured into four modules:
* **config**: Contains project-wide configuration, such as the Checkstyle rules used to enforce code style
* **core**: Contains the core domain classes (`Note`, `NoteList`, `User`) and the application's logic
* **persistence**: Handles saving and loading notes to and from file
* **ui**: Contains the user interface code
* **coverage-report**: Contains the JaCoCo test coverage 

The file structure is as shown in the diagram bellow.

### Eclipse Che link: [Open in Eclipse Che](https://che.iaas.ntnu.no/#https://git.ntnu.no/IT1901-2026-groups/gr2601.git?new)

### Requirements
* Java version: 21.0.12.1
* Maven version: 3.9.16

### Dependencies 
* JavaFX version: 21
* JUnit version: 5.12.2
* TestFX version 4.0.18
* Hamcrest version 3.0

### File structure
```
└───gr2601
    └───tonote
        ├───config
        │   └───checkstyle
        ├───core
        │   ├───src
        │       ├───main
        │       │   └───java
        │       │       └───core
        │       │           - The Note, NoteList and User classes are in this package.
        │       └───test
        │           └───java
        │               └───core
        │                   - Testfiles for the core module are located here
        ├───persistence
        │   ├───src
        │       ├───main
        │       │   └───java
        │       │       └───persistence
        │       │           - The file handling is located here
        │       └───test
        │           └───java
        │               └───persistence
        ├───ui
        │  │   
        │  ├───src
        │      ├───main
        │      │   ├───java
        │      │   │   └───ui
        │      │   │       - The controller used in the project is located here.
        │      │   │           
        │      │   └───resources
        │      │       └───ui
        │      └───test
        │          └───java
        │              └───ui
        │             
        ├───coverage-report
            - The JaCoCo test coverage is located here.
     



        






```