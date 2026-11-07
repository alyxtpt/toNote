# Workflow

This document describes our workflow: how we work together as a team to get from the requirements of a deliverable to a finished release. It follows a release from start to finish, from the planning meeting to the delivery.

The technical conventions each member follows along the way, such as issue templates, labels, branches, commits, pull requests and merging, are described in [work-practices.md](work-practices.md).

The workflow was set up at the start of the project. It builds on the experience some of our group members have from working in agile development teams. It is written down in our contributing guidelines, and the team follows it strictly.

## Overview

Each release follows the same cycle:

1. A **sprint** and a matching **milestone** are created for the deliverable.
2. The team holds a **planning meeting** and writes issues that cover the whole assignment.
3. All issues are tracked on the **project board**.
4. Members **pick up issues** themselves and often work on them in pairs.
5. Progress is coordinated through **Discord** and **weekly meetings**.
6. Every change is **reviewed** by another team member before it is merged into `main`.
7. Before the delivery, we **meet our teaching assistant** to get feedback.

Within the sprint, each issue goes from idea to merged code like this:

1. The issue is created from one of our [issue templates](work-practices.md#issue-templates).
2. It is [labelled](work-practices.md#labels), given a [priority and size](work-practices.md#priority-and-size), and placed on the [project board](#project-board).
3. Development happens on a dedicated [branch](work-practices.md#branches) created from `main`.
4. Work is committed in small, "bite-sized" [commits](work-practices.md#commits) that follow our commit template.
5. When the work is ready, a [pull request](work-practices.md#pull-requests) is opened using our PR template.
6. At least one team member who did not work on the branch [reviews](#review-and-merge) and approves the pull request.
7. The pull request is [squash merged](work-practices.md#merging) into `main`, the branch is deleted and the issue is moved to "Done".

## Sprints and milestones

We run one sprint per deliverable. Each sprint has a matching milestone on GitHub, and every issue and pull request in the sprint is assigned to that milestone. This lets us track progress towards each deliverable in one place.

## Planning the release

When a new deliverable is published, we always hold a meeting where we go through the assignment and write issues that together cover the full assignment description.

Anything required by the assignment gets **High** priority, while everything else gets **Medium** or **Low**. This way the requirements for each deliverable are always finished before extra functionality. How priority and size are set on each issue is described in [work-practices.md](work-practices.md#priority-and-size).

## Project board

All issues are added to the group's project board. The board has these statuses:

| Status          | Meaning                                                                                     |
| --------------- | ------------------------------------------------------------------------------------------- |
| **Backlog**     | Planned, but not prioritised yet, or blocked by other issues that must be completed first   |
| **Ready**       | High priority and ready to be picked up                                                     |
| **In progress** | Being worked on, with an assignee                                                           |
| **In review**   | A pull request is open and waiting for review                                               |
| **Done**        | Merged into `main`                                                                          |

An issue gets a status as soon as it is created, and is moved along as the work progresses. This way the board always shows the current state of the project, and everyone can see what is being worked on and what is ready to be picked up.

## Picking up issues

We do not distribute the issues in the planning meeting. Instead, each member assigns themselves to issues from "Ready" during the sprint. This works because we trust each other to pick up work and follow through. If someone wants help or a partner for a task, they either plan this in advance or ask on Discord along the way. Our experience is that this works well, and that everyone in the team is willing to step in where they are needed.

## Pair programming

We pair program on many of our tasks, most often in person and sometimes over Discord. These sessions are usually spontaneous, and whoever has time joins. Pair programming lets us discuss solutions as we write the code, and it spreads knowledge of the codebase across the team.

Both partners are credited in the commit history with a `Co-authored-by` line. See [work-practices.md](work-practices.md#linking-issues-and-co-authors) for details.

## Communication

Almost all communication in the team happens on Discord. We use it for questions, coordination and for agreeing on when to meet. Having one main channel means everyone knows where to find information, and nothing gets lost between different platforms.

Discussions tied to specific code or tasks take place on GitHub, for example review comments on pull requests. This keeps feedback and decisions next to the code they concern, so that feedback is easy to act on and keep track of.

## Meetings

We hold at least one meeting per week, on Tuesdays at 12:00 in A3. The number of weekly meetings and the time of day can change based on necessity and availability. In these meetings we go through the status of the project on the project board and agree on what to do next.

We also meet our teaching assistant at least once before each deliverable to get feedback on our work. The feedback is used to improve the current release where possible, and to adjust our workflow for the next one.

## Review and merge

No change reaches `main` without being reviewed by a team member who did not work on the branch. The reviewer shares responsibility for what is merged, and checks that the changes meet our standards for code quality, tests and documentation. Feedback is given as comments on the pull request, and the author and reviewer resolve all threads together before the pull request is merged.

The detailed rules for pull requests, reviews and merging are described in [work-practices.md](work-practices.md#pull-requests).

## Roles and responsibilities

We do not have formally assigned roles in the team. However, responsibilities sometimes develop naturally based on experience and the needs of the project.

Two of our members have more extensive experience in project development and Git use. When someone is stuck or has a question, they are often the first people others ask, and they regularly join others for pair programming. This speeds up learning for the rest of the team and helps everyone become familiar with our tools and the codebase.

Apart from this, responsibility is shared equally across the team:

- **Issues**: A member who assigns themselves to an issue is responsible for completing it and meeting its acceptance criteria, or for asking for help if they get stuck.
- **Reviews**: The reviewer of a pull request shares responsibility for what is merged into `main`.
- **Workflow**: Everyone is responsible for following our workflow and the conventions in [work-practices.md](work-practices.md), since keeping `main` clean depends on it.
- **Raising concerns**: Everyone shares the responsibility to bring up issues or concerns, either in the weekly meeting or on Discord.

## Changes during the project

We have adjusted our workflow as the project has progressed:

- **More pair programming**: As the tasks have become more complex, members with more experience have started pairing up with less experienced members on the hardest tasks. The less experienced member learns how a complex problem is approached, and gets to know parts of the codebase they might not otherwise work on. We have also pair programmed more overall as the workload has increased. Working together keeps our motivation up when there is a lot to do, and having a partner makes it easier to get unstuck and keep making progress.
- **More thorough reviews**: After release 2, our teaching assistant pointed out that our pull request reviews needed more substantial feedback. Many reviews only contained comments like "looks good", without saying what had been checked or what could be improved. During release 3 we have worked on this, and most pull requests now receive several constructive comments on the code, tests and documentation. There is still room for improvement, and we continue to work on giving more thorough reviews.
