# Documentation for Release 2

This document explains the functionality and choices made in our second release.

## Functionality

In the second release, we expanded the existing functionality of the app while prioritizing code quality and thorough test coverage.

The new features are:

- Users can register, log in and log out.
- Users can only see their own notes.

In addition, we migrated from JSON to SQLite, added SpotBugs, and improved our report site so that it now displays test coverage, Checkstyle violations and SpotBugs warnings.

### Screenshots of current functionality

The following screenshots show the current state of the app:

#### Log in

![Log in](../assets/release-2/login.png)

#### Register

![Register](../assets/release-2/register.png)

#### Note and popup view

![Note and Popup](../assets/release-2/noteandpopup.png)

## Workflow and issues in the second sprint

The following sections describe our workflow, our collaboration and the issues we encountered during the second sprint.

### Workflow with Git

We continued with the workflow from the first sprint, where every development task is created as an issue with a clear title and appropriate labels. This makes it easy to see what needs to be done, who is working on what, and how each piece of work relates to the rest of the project.

For our main user story, we created an overview issue describing the story and the implementation needed to complete it. We then broke it down into sub-issues, one for each module affected. This let the pairs work on separate parts of the story in parallel, while the overview issue gave us a single place to follow the overall progress.

### Pair programming

Pair programming was a requirement in this sprint, and we made it a central part of our workflow. Members first formed pairs around the issues they wanted to work on, and each pair then worked together on the same computer during our weekly meetings. When an issue was large and required more time, the pair continued on campus or joined a call on Discord and shared their screen to work together digitally.

Pair programming gave us several benefits. It allowed us to pair experienced members with less experienced ones, so that everyone gained a better understanding of the codebase while contributing to real tasks. Having two people reviewing the code as it was written also helped us catch mistakes early and discuss design choices before they ended up in the codebase. This supported our goal of prioritizing code quality in this release.

### Scrum workflow

We held weekly meetings on either Monday or Tuesday at 12:00. In these meetings, each pair presented what had been done since the previous meeting, and we discussed the current state of the release, any problems, and what needed to be done next.

In contrast to the first sprint, where tasks were assigned to individual members, tasks were now assigned to pairs. This made it natural for the pairs to take shared responsibility for their issues and to support each other along the way.

Between meetings, we continued to use Discord for sharing information, asking for help, clarifying tasks and discussing problems and possible solutions.

### Issues encountered in the second sprint

We encountered issues when migrating our persistence from JSON to SQLite. Because the migration was a large task, many other issues could not begin until it was finished. For instance, the UI for registration, login and logout had to wait, since it depended on the new persistence solution.

The migration also changed the structure of the project, so the root README had to be reworked twice. The class, package and sequence diagrams had to be postponed until the migration was completed, since the methods in the classes were outdated. In addition, the new methods that were introduced lowered our test coverage, so we had to write further tests to restore it.

## Test coverage

![Test coverage](../assets/release-2/test-coverage.png)

## Burn up diagram

![Burn up](../assets/release-2/burn-up.png)
