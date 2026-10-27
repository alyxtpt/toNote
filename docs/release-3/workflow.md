# Workflow

This document describes our workflow: how a piece of work moves from an idea to merged code on `main`.

The workflow was set up at the start of the project. It builds on the experience some of our group members have from working in agile development teams. The workflow is written down in our contributing guidelines, and the team follows it strictly. Every change to `main` goes through the steps described below.

## Overview

1. Every task starts as an **issue** created from one of our issue templates.
2. The issue is labelled, given a priority and size, and placed on the **project board**.
3. Development happens on a dedicated **branch** created from `main`.
4. Work is committed in small, "bite-sized" **commits** that follow our commit template.
5. When the work is ready, a **pull request** is opened using our PR template.
6. At least one team member who did not work on the branch **reviews** and approves the pull request.
7. The pull request is **squash merged** into `main`, the branch is deleted and the issue is moved to "Done".

## Sprints and milestones

We run one sprint per deliverable. Each sprint has a matching milestone on GitHub. Every issue and pull request in the sprint is assigned to that milestone. This lets us track progress towards each deliverable in one place.

## Issues

### Issue templates

All work starts as an issue. We have three issue templates:

- **Feature**: for new functionality. It describes the feature (Summary), why it is needed (Background), how to implement it (Implementation Steps) and when it counts as done (Acceptance Criteria).
- **Fix**: for bugs. It describes the problem, the steps to reproduce it, the expected and actual behaviour, a proposed fix and the acceptance criteria.
- **Documentation**: for new or updated documentation. It describes what to document, why it is needed, what to write and the acceptance criteria.

Every template has a section for acceptance criteria written as checkboxes. When a commit fulfils a criterion, the box is checked, so the issue always shows how far the work has come.

Issue titles start with a verb in the imperative mood, such as "Create", "Write" or "Implement".

### User stories

User stories are issues with the label **Story**. A story issue does not get its own branch. Instead, it is split into sub-issues that together satisfy the story's acceptance criteria. Each sub-issue follows the normal workflow.

### Labels

Every issue and pull request gets one label from each of these categories:

| Category     | Labels                                                          |
| ------------ | --------------------------------------------------------------- |
| **Area**     | Frontend, Backend, Docs                                         |
| **Priority** | High, Medium, Low                                               |
| **Type**     | Feature, Bug, Fix, Documentation, Refactor, Test, Chore         |

We do not use GitHub's built-in "Issue Type" field. The type labels cover the same need.

### Priority and size

Anything required by the assignment description gets **High** priority. Everything else gets **Medium** or **Low**. This way the requirements for each deliverable are always finished before extra functionality.

The size of an issue is estimated by the person who creates it.

### Project board

All issues are added to the group's project board. The board has these statuses:

| Status          | Meaning                                                                                     |
| --------------- | ------------------------------------------------------------------------------------------- |
| **Backlog**     | Planned, but not prioritised yet, or blocked by other issues that must be completed first   |
| **Ready**       | High priority and ready to be picked up                                                     |
| **In progress** | Being worked on, with an assignee                                                           |
| **In review**   | A pull request is open and waiting for review                                               |
| **Done**        | Merged into `main`                                                                          |

An issue gets a status as soon as it is created, so the board always shows the current state of the project.

## Branches

Every issue that is developed gets its own branch. To start work on an issue:

1. Set yourself, and your pair programming partner if you have one, as assignees.
2. Move the issue to "In progress".
3. Stash or revert any uncommitted changes.
4. Check out `main` and run `git pull` to get the latest version.
5. Create the branch from `main`.

Branch names follow the format `<type>/<short-description>`, where the type matches the type of the issue. For example: `docs/write-javadoc-for-notes`.

Branches are merged into `main` through an approved pull request. They are deleted after the merge.

## Commits

### Commit template

We use a shared commit template, which each member enables with:

```bash
git config commit.template .github/commit_template.txt
```

The template has this structure:

```
<type>(optional scope): <title>

[description, what & why]

Issue: #
Co-authored-by: <one line for each team member>
```

The title is at most 50 characters. Lines in the description are at most 72 characters.

### Commit types

| Type         | Description                                                                |
| ------------ | -------------------------------------------------------------------------- |
| **feat**     | Adding a new feature or functionality.                                     |
| **fix**      | Fixing a bug or incorrect behaviour.                                       |
| **docs**     | Updating documentation, comments or README files.                          |
| **test**     | Adding or modifying tests.                                                 |
| **chore**    | Non-user-related changes (e.g. updating `.gitignore`, cleaning up files).  |
| **refactor** | Changing existing code without affecting functionality.                    |

A scope, for example `fix(frontend): ...`, is optional.

### Linking issues and co-authors

Every commit references its issue in the `Issue:` field. When we pair program, the partner is credited with a `Co-authored-by:` line using their NTNU name and e-mail. This documents who worked together on each change.

Example:

```
fix(frontend): Prevent double submission of form

Remove double calls to the submission function to prevent double
submission.

Issue: #6
Co-authored-by: Name Surname <username@stud.ntnu.no>
```

## Pull requests

### Opening a pull request

When the work on a branch is finished, the developer opens a pull request. The title follows the same format as a commit title, for example `fix: Prevent double submission of form`.

The pull request template asks for:

- a description of the changes
- the related issue, linked with `Closes #<issue number>` so it closes automatically on merge
- how the changes have been tested
- screenshots, if relevant

The template also has a checklist the author goes through before asking for review:

- The PR has correct labels (area, priority, type) and milestone (current sprint).
- The code follows the style guidelines of the project.
- The author has reviewed their own code.
- Hard-to-understand code is commented.
- The documentation is updated.
- The changes generate no new warnings.
- Tests are added that prove the fix works or that the feature works.
- New and existing unit tests pass locally.

### Metadata

- **Assignees**: everyone who contributed to the branch.
- **Labels**: the same categories as for issues.
- **Milestone**: the current sprint.
- **Project**: not set on the PR, since the linked issue already handles this.
- **Reviewer**: someone who is not an assignee.

When the pull request is opened, the issue moves from "In progress" to "In review".

### Review

At least one reviewer must approve a pull request before it is merged. If the reviewer leaves comments, all threads must be resolved first. After making changes, the author re-requests review so there are no misunderstandings about whether the changes are accepted.

We would have liked to enable branch protection on `main`, but this is not possible due to restrictions in NTNU's GitHub organisation. Keeping `main` clean therefore depends on everyone following this process, which the team does.

## Merging

Approved pull requests are merged with **Squash and merge**. All commits on the branch become one commit on `main`, so each commit on `main` represents one finished issue.

GitHub generates the commit title from the PR title and number. We replace the default body with a normal commit body following our template. The default body can contain wrong `Co-authored-by` fields or text copied from the PR description. Every contributor to the branch gets their own `Co-authored-by` line, except the person who authors the merge commit.

After the merge, the branch is deleted and the issue is moved to "Done".

### Handling merge conflicts
 
Conflicts are resolved locally on the feature branch, never directly on `main`:
 
1. Commit or stash any uncommitted changes.
2. Run `git fetch origin` and `git merge origin/main`.
3. Resolve the conflicts in the marked files. If it is unclear which version is correct, talk to the person who wrote the other change.
4. Run `mvn clean verify` to check that the project still builds and that all tests pass.
5. Commit the merge and push. The pull request updates automatically.
If a merge goes wrong, `git merge --abort` returns the branch to the state it was in before the merge started.
 
#### Example from the project
 
In one case, a group member had an outdated branch and pulled from `main`. This caused conflicts that were hard to resolve, and he solved it with these commands:
 
```bash
git merge --abort
git fetch
git reset --hard origin/main
```
 
`git merge --abort` cancelled the failed merge. `git fetch` downloaded the latest state of the repository on GitHub. `git reset --hard origin/main` then made the local branch identical to `main` on GitHub.
 
Note that `git reset --hard` permanently deletes all local commits and uncommitted changes on the branch. It is only safe when the branch has no work worth keeping. If it does, save the work first, for example with `git branch backup-<branch-name>`, before resetting.

## Changes during the project

We have made small changes to the workflow as problems came up:

- **Co-authors in the commit template**: At first, the `Co-authored-by` lines had to be typed by hand, copying names and e-mails for each partner. This was a tedious extra step. We added a line for every team member to the commit template, so now we only delete the lines for people who did not take part.
- **Issue reference**: The template now says `Issue: #` instead of `Issue:`, so only the issue number needs to be typed.
- **Priority field in the project**: At first, priority was set in two places: as a `priority:` label on the issue and as a "Priority" field in the GitHub project. This meant the same information had to be entered twice, and the two values could easily end up out of sync when one was updated and the other was forgotten. In release 3 we removed the project field and now only use the label. The label shows up both on the issue and in the project view, so nothing was lost.