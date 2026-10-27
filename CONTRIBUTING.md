# Contributing

## Issues

### Using issue templates

We have dedicated issue templates for various issues:

- Documentation
- Features
- Fixes

It is highly encouraged to select one of them when making an issue from the [issues page](https://git.ntnu.no/IT1901-2026-groups/gr2601/issues) or the [project page](https://git.ntnu.no/orgs/IT1901-2026-groups/projects/3).

![](docs/assets/contributing/issue-template.png)

### Labels

We have 3 categorical labels for issues (and pull requests):

- **Area**: Which area of the codebase the issue touches
  - **Frontend**
  - **Backend**
  - **Docs**
- **Priority**: How important the issue is
  - **High**
  - **Medium**
  - **Low**
- **Type**: What type of issue
  - **Feature**: New feature or functionality
  - **Bug**: For bug reporting
  - **Fix**: Fix something
  - **Documentation**: Improvements or additions to documentation
  - **Refactor**: When something needs refactoring
  - **Test**: Test-related changes
  - **Chore**: Routine tasks

Additionally, we have the "type" label **Story** only meant for *user stories*. These are issues that should not have a development branch themselves, but rather have sub-issues that together satisty the user story acceptance criteria.

### Issue format

- The title should start with a verb in the imperative mood, eg. "Create", "Write", "Implement"
- Follow the comments from the template to fill out the description's "Summary", "Background" etc.
- Set appropriate labels (area, type, priority)
- Set project to "gr2601" and milestone to the current sprint
- Set project labels "Size" (XS, S, M, L, XL) and "Sprint" (current sprint)
- Set project status to Backlog
- Assignee does not need to be set immediately unless known
- Issue Type is NOT used for this project, as we use the labels "type:" instead

### Example:

When a backend class needs to be "JavaDoced" one could for example:

![](docs/assets/contributing/issue-template-javadoc.png)

Immediately upon creating the issue, its status should be updated for the project. If the issue is a backlog issue, add it to "Backlog". If the issue is high priority, add it to "Ready". Otherwise, if the issue is developed on immediately, add it to "In progress" along with an assignee.

Make sure to also set the priority and size tags (which are used for the project view) to appropriate values.

![](docs/assets/contributing/issue-projects.png)

If everything is done as written here, the issue will appear on our [project page](https://git.ntnu.no/orgs/IT1901-2026-groups/projects/3) which gives a clean overview over development status.

![](docs/assets/contributing/project-view.png)

### Starting development on an issue

To start development on an issue:

- Set yourself and the pair programmer(s) as the assignee
- Move the issue status to "In progress"
- If you have any old uncommited changes, stash them or revert the changes
- In 99% of cases, you want to branch off `main`, so `git checkout main`
- Do a `git pull` to get the latest environment
- Create and switch to the development branch using `git checkout -b docs/write-javadoc-for-notes`
- You are now ready to develop
- After making a "bite-sized" change, you should make a commit using the guide below

## Commits

We have a template for commit syntax, which you can apply using:

```bash
git config commit.template .github/commit_template.txt
```

The template looks like this when active:

```
<type>(optional scope): <title>

[description, what & why]

Issue:
Co-authored-by: Forename Surname <username@domain.com>
```

![](docs/assets/contributing/commit-template.png)

### Types and scope

- Every commit should have a type, use the table underneath to assign a appropriate one to your commit.
- Scopes are optional, if you are unsure on how to assign them you should just remove it when creating your commit.

| Type         | Description                                                                |
| ------------ | -------------------------------------------------------------------------- |
| **feat**     | Adding a new feature or functionality.                                     |
| **fix**      | Fixing a bug or incorrect behavior.                                        |
| **docs**     | Updating documentation, comments, or README files.                         |
| **test**     | Adding or modifying tests.                                                 |
| **chore**    | Non-user-related changes (e.g., updating `.gitignore`, cleaning up files). |
| **refactor** | Making changes to existing code that do not affect functionality.          |

### Title and description

The title should be short and concise.

The description should go into further detail on what changes you have made in this commit and why.

Additionally, make sure the points below are also satisfied:

![](docs/assets/contributing/commit-messages.png)

If you find it tedious to check every line for 50 or 72 characters, you can apply these configurations to warn you in VSCode (`Ctrl+Shift+P` -> "Preferences: Open User Settings (JSON)"):

```json
"git.inputValidation": true,
"git.inputValidationSubjectLength": 50,
"git.inputValidationLength": 72,
```

![](docs/assets/contributing/commit-line-length.png)

### Issue and co-authored-by

Always link the commit to the related issue.

When working with another member of the dev team, use their NTNU name and NTNU e-mail in the "Co-authored-by:" field.

- **Tien**: `Tien Quoc Tran <tient@stud.ntnu.no>`
- **Andreas**: `Andreas Opdahl <andreopd@stud.ntnu.no>`
- **Thien**: `Thien-Phi Alexander Tran <tptran@stud.ntnu.no>`
- **Tony**: `Tony Ngo <tonyng@stud.ntnu.no>`
- **Aleksandar**: `Aleksandar Mirkovic <aleksmir@stud.ntnu.no>`
- **Sverre**: `Sverre Manum-Fystro <sverrman@stud.ntnu.no>`

### Commit examples

**Example without scope and co-authored-by (minimum):**

```
fix: Prevent double submission of form

Remove double calls to the submission function to prevent double
submission.

Issue: #6
Co-authored-by:
```

**Example with scope and multiple co-authored-by:**

```
fix(frontend): Prevent double submission of form

Remove double calls to the submission function to prevent double
submission.

Issue: #6
Co-authored-by: Tien Quoc Tran <tient@stud.ntnu.no>
Co-authored-by: Andreas Opdahl <andreopd@stud.ntnu.no>
```

### Acceptance criteria

If a commit completes a criterion written in the issue, its checkbox can be clicked on to track and signal current progress of an issue.

## Pull requests

When development is finished or ready for review, a pull request should be made. We want to avoid pushing to `main` as much as possible, and since the branch protection feature is disabled on GitHub it is up to us to sustain this ideal.

### Using PR templates

When making a pull request, the template should automatically apply. Make sure to fill it out properly. Make sure the title is like a commit subject line, for example `fix: Prevent double submission of form`

### PR metadata

- Set the assignees to whomever contributed to the feature branch
- Set the appropriate labels (refer to ["Issues" -> "Labels"](#labels) above)
- Do NOT set the project; This is already handled by the issue
- Set the milestone to the current sprint
- Set the reviewer to someone else than the assignees

![](docs/assets/contributing/pull-request.png)

After the metadata has been set, the corresponding issue should be moved from "In progress" to "In review". You can do this for example by simply dragging the issue in our [project page](https://git.ntnu.no/orgs/IT1901-2026-groups/projects/3).

### Reviews and approval

Before merging a branch, at least one reviewer should approve the changes.

If the reviewer leaves comments, the comments or threads should be resolved before merging. It is also good practice to re-request review to avoid misunderstanding or misinterpretations.

### Merging

When it is finally time to merge a newly developed feature into `main`, it is done so primarily by "Squash and merge". This takes every commit from the feature branch and collapses it into one single commit. The title of the new commit should be automatically generated to be the same as the PR title + PR number, which is good. The body should be changed to be like a regular commit body (refer to ["Commits" -> "Commit examples"](#commit-examples) above). **Do not leave the default placeholder body, as it might contain the wrong "Co-authored-by" fields or additional text from the PR description itself**. For the Co-authored-by fields, every assignee (contributer to the feature branch) should have their own field except the one authoring the commit (in the image below it is "tient@stud.ntnu.no"), so if user1 (author), user2 (co-author) and user 3 (co-author) are assignees then only user2 and user3 needs their own separate Co-authored-by fields. 

![](docs/assets/contributing/squash-merge-commit.png)

After the merge has been done, you should delete the feature branch. Make sure to move the issue from "In review" to "Done". You should know how to do this already if you have been following this guide. (If not, it can be done by dragging the issue in our [project page](https://git.ntnu.no/orgs/IT1901-2026-groups/projects/3))

# Help

If you ever feel stuck, never hesitate to reach out to another developer
