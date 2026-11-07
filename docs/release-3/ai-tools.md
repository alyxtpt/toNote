# Use of AI Tools

Throughout the project, across all three sprints, our team used AI tools as supporting tools in the development process. AI was primarily used to speed up progress through brainstorming, repetitive tasks, configuration, documentation, code suggestions, and problem solving. The tools were used to support our own work rather than replace the team's understanding or decision making.

## Tools Used

Mostly the same AI tools were used throughout the project:

- Claude Opus 5.5 (high effort), Sonnet 5.5
- NTNU Models, primarily Kimi K2.6 and GLM-5.3 (including GLM-5.3-Flash)
- GPT-6 Astra
- Github Copilot

## How AI Use Evolved Across the Sprints

Our use of AI changed alongside the growing demands of the project. Some uses were constant throughout: assisting with developing tests, code suggestions, explaining code and concepts, debugging help, and language refinement of documentation. Other uses were tied to the spesific rquirements for each sprint.

### Sprint 1: Repository Configuration and Basic Functionality

The first sprint focused on setting up the repository and getting a simple application running. AI was mainly used for:

- Configuring the Maven `pom.xml` files.
- Setting up Checkstyle and SpotBugs.
- Configuring JaCoCo for test coverage reporting.
- Setting up a proper module structure with correct exports.
- General programming and documentation help and feedback.
- Generating FXML files as starting templates, with the necessary components already in place, which we then developed further and adapted ourselves.

### Sprint 2: More Functionality, Persistence and Documentation

The second sprint required a full three-layer architecture, persistence, and considerably more documentation. AI was used for:

- Understanding how to create and configure persistence and database connections.
- Brainstorming and suggesting implementations for new functionality.
- Writing and improving tests across the modules.
- Assisting with documentation, such as structure, wording and review.
- Continued configuration help, such as GitHub Actions and dependency versions.
- FXML generation
- Giving reminders and guidance on Git usage, such as branching, merging, and resolving conflicts.

### Sprint 3: REST API, Extended Functionality and Further Documentation

The third sprint required a REST API, new functionality for our notes (filtering, searching and sorting), and the largest amount of documentation so far. AI was used for:

- Brainstorming and suggesting implementations for the REST API and the new note functionality.
- FXML generation
- Assisting with configuration, such as Maven site generation and Mockito setup.
- Assisting with the larger body of documentation, spelling checks and refinement of wording.

As the requirements became more complex and detailed, they called for new kinds of AI assistance, while the core uses stayed the same.

## How We Used AI

### Code and Development

Across the project, AI tools were used to assist with the following parts of development:

- Writing and improving tests for existing functionality.
- Brainstorming and suggesting possible implementations for new functionality.
- Assisting with configuration of Maven, code quality tools and testing tools.
- Explaining unfamiliar code and programming concepts.
- Assisting with debugging and identifying possible causes of errors.
- Giving reminders and guidance on Git usage.

All AI-suggested code was treated as suggestions rather than something to be copy-pasted. Every suggestion was scrutinized in detail and adapted to the needs of the project before we considered integrating it, and we only integrated code we fully understood and could justify.

### Documentation

We also used the AI tools to assist with documentation, including:

- Assisting with the structure of Markdown files.
- Reviewing documentation and correcting spelling mistakes.
- Improving the clarity and precision of written documentation.
- Improving wording and sentence structure.

### Problem Solving

When AI tools were used to suggest solutions to problems, the suggestions were discussed within the team before being implemented. We evaluated the potential advantages and disadvantages of the suggested solutions and considered whether they were appropriate for our project.

This allowed us to use AI as a tool for exploring possible solutions while keeping the final decisions within the team.

## Limitations and Risk

Throughout the project, we experienced several limitations when using AI-generated suggestions:

- AI sometimes suggested incorrect or outdated versions of dependencies, such as JaCoCo.
- AI also suggested incompatible versions of GitHub Actions.
- Some suggestions were based on standard GitHub environments and did not account for the fact that our project is hosted on NTNU's GitHub/GitLab environment.
- Because of this, AI-generated configuration could not always be used directly and had to be manually checked and adjusted.
- Generated code, such as FXML files, only served as a starting point and needed manual adjustment to fit our project structure and requirements.

These issues showed that AI tools do not always have sufficient context about the project's environment and various requirements. Therefore, suggestions involving dependencies, versions, and configuration need to be verified against the relevant documentation and task descriptions before being implemented.

## Reviewing and Verifying AI-Generated Suggestions

AI-generated content was never accepted automatically. Suggestions were reviewed by the team before becoming part of the project. For code, this included:

- Reading and understanding the generated code.
- Checking that it followed our project structure.
- Modifying suggestions where necessary.
- Running relevant tests or manually testing the functionality.
- Reviewing changes through our normal pull request process.

For documentation, we verified that AI-generated text accurately reflected our project and the team's decisions. All documentation, AI-assisted or not, was reviewed thoroughly through pull requests, where incorrect assumptions and unclear or contradictory information were corrected before merging.

## Responsible Use and Reflection

We used AI as a supporting tool rather than a replacement for our own work and decision making. AI-generated suggestions were discussed, reviewed, and verified before being included in the project. We remained responsible for understanding the code and documentation we contributed.

Looking back across all three sprints, we found that AI was useful for increasing productivity and exploring possible solutions. Our use of AI grew more varied as the project grew in scope, moving from repository configuration in the first sprint, to persistence and documentation in the second, and to a REST API and extended functionality in the third. However, issues such as incorrect dependency versions and suggestions that did not fit our development environment showed the importance of not relying on AI blindly.

We found AI to be most useful when combined with our own knowledge, team discussions, and verification.
