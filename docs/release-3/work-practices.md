# Work practices
 
This document describes how we work together as a team: how we communicate, meet, plan and share the work. The technical process from issue to merged code is described in [workflow.md](workflow.md).
 
## Communication
 
Almost all communication in the team happens on Discord. We use it for questions, coordination and for agreeing on when to meet. Having one main channel means everyone knows where to find information, and nothing gets lost between different platforms.

Discussions tied to specific code or tasks take place on GitHub, for example review comments on pull requests. This keeps feedback and decisions next to the code it concerns, so that feedback is easy to act on and keep track of.
 
## Meetings
 
We regularly hold at least one meeting per week on Tuesdays at 12:00 in A3, but the number of weekly meetings and the time of day are subject to change based on necessity and availability. In these meetings we go through the status of the project and agree on what to do next.
 
In addition, we meet our teaching assistant at least once before each deliverable to get feedback on our work.
 
We also meet to pair program. These meetings are more spontaneous, and whoever has time joins.
 
## Roles and responsibilities
 
We do not have formally assigned roles in the team. However, responsibilities sometimes develop naturally based on experience and the needs of the project.
 
Two of our members have more extensive experience in project development and Git use. When someone is stuck or has a question, they are often the first people others ask, and they regularly join others for pair programming. This speeds up learning for the rest of the team and helps everyone become familiar with our tools and the codebase.
 
Apart from this, responsibility is shared equally across the team:
 
- **Issues**: A member who assigns themselves to an issue is responsible for completing it and meeting its acceptance criteria, or for asking for help if they get stuck.
- **Reviews**: The reviewer of a pull request shares responsibility for what is merged into `main`, and checks that the changes meet our standards for code quality, tests and documentation.
- **Workflow**: Everyone is responsible for following our workflow, since keeping `main` clean depends on it.
- **Raising concerns**: Everyone shares the responsibility to bring up issues or concerns, either in the weekly meeting or on Discord.
 
## Planning and assigning tasks
 
When a new deliverable is published, we always hold a meeting where we go through the assignment and write issues that together cover the full assignment description. Requirements from the assignment get high priority, as described in [workflow.md](workflow.md#priority-and-size).
 
We do not distribute the issues in this meeting. Instead, each member assigns themselves to issues during the sprint. This works because we trust each other to pick up work and follow through. If someone wants help or a partner for a task, they either plan this in advance or ask on Discord along the way. Our experience is that this works well, and that everyone in the team is willing to step in where they are needed.
 
## Pair programming
 
We pair program on many of our tasks, most often in person and sometimes over Discord. Pair programming lets us discuss solutions as we write the code, and it spreads knowledge of the codebase across the team.
 
Both partners are credited in the commit history. The person who makes the commit adds a `Co-authored-by` line for their partner, using their NTNU name and e-mail. See [workflow.md](workflow.md#linking-issues-and-co-authors) for details.
 
## Changes during the project
 
While settling into the work practices described above, some adjustments happened naturally, mainly in how we use pair programming.
 
As the tasks have become more complex, members with more experience have started pairing up with less experienced members on the hardest tasks. The less experienced member learns how a complex problem is approached, and gets to know parts of the codebase they might not otherwise work on. This spreads knowledge across the team, so that more of us understand the codebase as a whole.
 
We have also pair programmed more overall as the workload has increased. Working together keeps our motivation up when there is a lot to do, and having a partner makes it easier to get unstuck and keep making progress.

After release 2, our teaching assistant pointed out that our pull request reviews needed more substantial feedback. Many reviews only contained comments like "looks good" or similar, without saying what had been checked or what could be improved. During release 3 we have worked on this, and most pull requests now receive several constructive comments on the code, tests and documentation. There is still room for improvement, and we continue to work on giving more thorough reviews.