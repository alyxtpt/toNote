# Documentation for Release 3

This document explains the functionality and choices made in our third release.

## Functionality

In the third release, we expanded the existing functionality of the app while prioritizing code quality and thorough test coverage.

The new features are:

- Users can search, filter and sort notes.
- Users can open toNote through executable deployments.

In addition, we developed a REST API that clients can connect to. We also revamped the maven site with module information and increased the test coverage as high as we could. A bug in the UI when typing without a selected note was also fixed.

### Screenshots of current functionality

The following screenshots show the current state of the app:

#### Note searching

![Note searching](../assets/release-3/searching.png)

#### Note filtering and sorting

![Note filtering and sorting](../assets/release-3/filtering-sorting.png)

## Workflow and issues in the third sprint

The following sections describe our workflow, our collaboration and the issues we encountered during the third sprint.

### Workflow with Git

We continued with the workflow from the first and second sprint, where every development task is created as an issue with a clear title and appropriate labels. This makes it easy to see what needs to be done, who is working on what, and how each piece of work relates to the rest of the project.

For our main user story, we created an overview issue describing the story and the implementation needed to complete it. We then broke it down into sub-issues, one for each module affected. This let the pairs work on separate parts of the story in parallel, while the overview issue gave us a single place to follow the overall progress.

### Pair programming

Pair programming was a requirement in this sprint, and we made it a central part of our workflow. Members first formed pairs around the issues they wanted to work on, and each pair then worked together on the same computer during our weekly meetings. When an issue was large and required more time, the pair continued on campus or joined a call on Discord and shared their screen to work together digitally.

Pair programming gave us several benefits. It allowed us to pair experienced members with less experienced ones, so that everyone gained a better understanding of the codebase while contributing to real tasks. Having two people reviewing the code as it was written also helped us catch mistakes early and discuss design choices before they ended up in the codebase. This supported our goal of prioritizing code quality in this release.

### Scrum workflow

We held weekly meetings on either Monday or Tuesday at 12:00. In these meetings, each pair presented what had been done since the previous meeting, and we discussed the current state of the release, any problems, and what needed to be done next.

Similarly to the second sprint, tasks were assigned to pairs. This made it natural for the pairs to take shared responsibility for their issues and to support each other along the way.

Between meetings, we continued to use Discord for sharing information, asking for help, clarifying tasks and discussing problems and possible solutions.

### Issues encountered in the second sprint

The main challenges for this release has been documented [here](./challenges.md)

## Test coverage

![Test coverage](../assets/release-3/test-coverage.png)

## Burn up diagram

![Burn up](../assets/release-3/burn-up.png)

The image was taken the day before the sprint ended. In contrast to the other sprints, our burn-up is much more linear-looking this time, which is a great improvement.
