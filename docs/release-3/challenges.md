# Challenges

The two biggest challenges our group faced, and what we learned

---

## Challenge 1: SQLite Migration

### What happened

During release 2, while migrating from JSON to SQLite, we had to refactor the persistence handlers that stored notes.

These handlers were central to the controllers that used them, like the UI which we were redesigning at the same time. The UI depended on the refactored handler methods, so it couldn't be implemented until the migration was finished.

### Why it was a challenge

The database was technically complex for most of the group and with little prior SQLite experience, the migration took much longer than expected, delaying all dependent issues. This bottleneck slowed the entire project down.

### How we solved it

- For the UI, we finished all the parts that **didn't** depend on the database.
- We developed and refactored the most important parts of the persistence module alongside the SQLite migration on the same branch, to mitigate the bottleneck and accelerate progress.
- We kept each other updated on migration progress, so bottlenecked work could be completed efficiently once it was done.

### What we learned

We agreed to prioritize larger issues in the future by assigning more people to them or starting them earlier.

---

## Challenge 2: Slow Pull Request Reviews

### What happened

Throughout the project reviewing pull requests took longer than intended, open pull requests piled up.

Since every change required review before merging, completed work was stuck waiting instead of being integrated, making our commits to `main` inconsistent over time.

### Why it was a challenge

Everyone worked on their own issues in parallel, so reviewing always competed with writing code for time. As students, we sometimes had to prioritize other assignments, and some pull requests were large and difficult to review, making people postpone them.

The result was a vicious cycle: late reviews led to bigger batches of changes, which made the next reviews even slower.

### How we solved it

We agreed on a few ground rules:

- Remind each other of pull requests that need reviewing.
- Delegate time better between our own branches and reviewing.
- Communicate when someone needs help with a review or is busy with other assignments.

### What we learned

Code review is part of the work, not an interruption to it. Planning and reminding each other of review time made the whole workflow smoother and our releases less stressful.

---

## Summary

Both challenges involved work that depended on other work: the UI redesign was blocked by the SQLite migration, and completed features by slow reviews. In both cases, the problem was planning around dependencies and limited time, not a lack of skill or effort.

Despite this, we completed the migration and delivered the redesigned UI on time and established ground rules that kept development and code reviews flowing. We learned to spot bottlenecks early, give large issues more people and time, communicate sooner when stuck or busy, and treat reviewing as a shared responsibility. All of which are lessons we will carry into future projects.
