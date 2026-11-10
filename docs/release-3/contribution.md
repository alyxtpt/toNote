# Contributions

This document describes each team member's contributions to the project across releases 1–3.

---

## Sverre Manum-Fystro

Throughout the project, my main focus has been documentation and the processes the team works by, with some contributions to build tooling and the application itself.

In the first release, I worked on getting the project's foundation in place. I wrote parts of the root README, including the instructions for running the project, and contributed to the release documentation. I also worked on the Git setup that supports our work practices by adjusting the commit message template.

In the second release, I wrote most of the documentation describing how the team works. This included `workflow.md` and `work-practices.md`, which describe how we plan, develop, review and merge changes, as well as `teamwork.md`. I also helped update the documentation on our use of AI tools, and added SpotBugs to the build so that the code is checked by static analysis.

In the third release, I continued to maintain and improve the process documentation. After realising that we had misunderstood the two terms, I restructured the content of `workflow.md` and `work-practices.md` so that each document covers what it is meant to. I also took part in implementing searching of notes in the frontend, and contributed to the user story and documentation on sustainability.

---

## Aleksandar Mirkovic

Throughout the project, I have mainly contributed to documentation and frontend development of toNote. My work on the registration, login, and logout interfaces, as well as the sorting functionality for notes, has focused on making the application easier to use and navigate.

In the first release, I worked on setting up the root README, where I helped describe the application and its main features. I also contributed to the release 1 documentation, making sure that the project's goals, functionality, and progress were properly documented.

In the second release, I focused more on frontend development by implementing the user interfaces for registration, login, and logout. This involved creating the parts of the application that allow users to interact with the account system. I also updated `ai-tools.md` to document our use of AI tools during development and made further improvements to the root README.

In the third release, I worked on implementing the sorting functionality for notes, allowing users to organize their notes more easily. I also updated `teamwork.md` to reflect how our collaboration had developed throughout the project, including challenges we faced and lessons learned. Additionally, I helped write `sustainability.md`, where I reflected on the social, environmental, economic, and technical sustainability of toNote using the SusAF framework and our SusAD diagram.

---

## Thien-Phi Alexander Tran

Throughout the project, I mainly contributed to the core development, testing, and documentation of toNote, shifting from foundational work to testing, diagrams, and reflective documentation.

In the first release, I laid the foundation by co-developing the core User class, which stores users' notes and pinned notes, along with tests ensuring its correct behaviour, and helped set up the .mailmap file to keep the contribution history clean.

In the second release, I strengthened our test suite by co-writing missing database tests covering SQLException branches previously overlooked, and fixed the NoteList javadoc to document the exceptions its methods may throw. I also added class, package, and sequence diagrams of the core module and project, contributed to the teamwork documentation, and updated ai-tools.md, documenting our use of AI tools.

In the third release, I co-developed a UI component redesign, making input fields consistent and adding icons to improve accessibility. I updated the persistence documentation, including a foreign key fix found while examining the schema for normalization, and the root README diagrams to reflect the REST API architecture. Finally, I documented the project's two biggest challenges in challenges.md and updated teamwork.md for the final release, reflecting on our collaboration and lessons learned.

---

## Tien Quoc Tran

Throughout the project, I have been active in all areas of the development process including coding alongside repository maintenance. I had around 40 merges to main in total and around 5 PR reviews per release.

In the first release, I worked a lot on setting up the project. That included writing a contributing guide, setting up GitHub Projects, labels and milestones, and writing issue, PR and commit templates. I also configured the CI workflow, Checkstyle, Spotless and JaCoCo, along with extras like `.gitignore` and `.mailmap`. Code-wise, I developed and tested the core and persistence modules.

In the second release, I mainly worked on database migration. The migration was necessary for our authentication user story, which I wrote. Consequently, I wrote the persistence documentation. I did chores like updating dependencies, adding Spotbugs, updating old documentation and adding a maven site for our build tool reports.

In the third release, I focused on the REST API and deployment. Naturally, I wrote the REST API docs. I updated outdated and missing information in our documentation and on GitHub Pages. I also wrote the searching, filtering and sorting user story. Additionally, I fixed a UI bug and worked on increasing test code coverage.

---

## Tony Ngo

Throughout the project, my main focus has been the user interface of the application, along with some contributions to the documentation. I have been responsible for the design of the application and wrote all of its CSS stylesheets.

In the first release, I set up the UI module. I created the FXML layouts, the JavaFX controllers and the UI tests for our first two user stories: writing notes and pinning notes.

In the second release, I implemented the user story for registration and login, again with new FXML views, controllers and tests. I also helped with the migration of our persistence from JSON to an SQLite database, in addition to creating the PlantUML class, package and sequence diagrams.

In the third release, I implemented the final user story: searching, filtering and sorting notes. I helped with creating the deployment setup with jlink and jpackage, so that the server and the client are distributed as separate executables. In addition, I wrote `code-quality.md`, sped up our UI tests and redesigned several UI components for a more consistent look.

---

## Andreas Opdahl

Throughout the project, I contributed to most of the documentation and co-developed the REST API and the filtering functionality in the UI module. I had a core role in developing our git conventions for workflow and work practices, including all templates, and assisted the team with git-related issues throughout the project. I also confirmed that release requirements were satisfied, wrote developer-facing issues and reviewed PRs.

In the first release, I co-developed our workflow and work-practice conventions and formalized them as templates and a developer guide (`CONTRIBUTING.md`). I also had a central role in the project's foundation, including the initial modularized repository template and the choice of name (toNote), and wrote or assisted with both READMEs.

In the second release, I wrote `code-quality.md`, co-developed sequence diagrams, and assisted with the READMEs and user stories. I also made contributions to the deployable Maven test coverage site.

In the third release, I took part in most of the required documentation, including `ai-tools.md`, `code-quality.md`, `workflow.md`, `rest.md`, the READMEs and README diagrams. I also worked on `sustainability.md`, which reflects on toNote's sustainability using SusAF. Finally, I co-developed the REST API and filtering options in the UI.
