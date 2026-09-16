# Documentation for release 1
This document aims to explain the functionality and choices made in our first release. 

## Functionality
As described in assignment 1 we have made a simple app in this release with the following functionality:
* Writing notes
* Saving and deleting notes
* Pinning notes

## Screenshots of current functionality:
The following pictures are screenshots of the current functionality of the app in use:

## Mainscreen:
![Main view of the application](../assets/release-1/app-main.png)

## Notes view of the application
![Notes view of the application](../assets/release-1/app-notes.png)

## Workflow and issues in first sprint
The following sections describe our workflow, collaboration, and the issues we encountered during the first sprint.

## Workflow with git
During the first sprint, we created a separate branch for each issue or task. Once the work on an issue was completed, a merge request was created. Before merging into the main branch, another group member reviewed the changes. This helped us maintain code quality and gave us the opportunity to discuss and learn from each others implementations.

Each task had its own issue and was assigned to the group member responsible for completing it. For larger or more extensive issues, multiple group members could work together on the same issue. We also used labels, milestones, and GitLab Projects to maintain a clear overview of the tasks and progress towards Release 1.

## Scrum workflow
We had a fixed group meeting every Monday at 12:00. During these meetings, we presented what had been completed since the previous meeting, discussed the current state of the release, and decided what needed to be done next.

We also used these meetings to distribute work between the group members. In most cases, each member was responsible for their own issues, but we tried to distribute the workload in a way that made sense based on the size and complexity of the tasks.

In addition to our weekly meetings, we maintained regular communication through Discord. This allowed us to quickly ask for help, clarify tasks, and discuss problems that occurred between meetings.

## Issues encountered in the first sprint
One of the main challenges we encountered during the first sprint was related to the modular structure of the project. After setting up the modules, we initially forgot to add the necessary module dependencies to the individual pom.xml files. Since this was our first time creating a modular Maven project, this was a new concept for us.
Solving this problem gave us a better understanding of how dependencies between modules are configured and how Maven handles a multi-module project.
By the end of the first sprint, we had developed a working prototype with the core functionality planned for Release 1. 

The prototype allows users to create notes, delete notes, save notes, and pin important notes.
Overall, the first sprint gave us useful experience with Git workflows, code reviews, issue management, Maven, and working collaboratively on a modular project.

## Test coverage report
![Release 1 test coverage](../assets/release-1/coverage-report.png)

