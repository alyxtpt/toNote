# Use of AI Tools
During the second sprint, our team used AI tools as supporting tools throughout the development process. AI was primarily used to assist with repetitive tasks, documentation, code suggestions, and problem solving. The tools were used to support our own work rather than replace the team's understanding or decisionmaking.

## Tools Used
During the second sprint, we used the following AI tools:

- Claude Opus 5.5
- NTNU Models, primarily Kimi K2.6 and GLM-5.3
- GPT-6 Astra

## How We Used AI

### Code and Development

AI tools were used to assist with several parts of the development process, including:

- Writing and improving tests for existing functionality.
- Understanding how to create and configure database connections.
- Suggesting possible implementations for new functionality.
- Explaining unfamiliar code and programming concepts.
- Assisting with debugging and identifying possible causes of errors.

We used the code as suggestions rather than code that could automatically be added to the project.

### Documentation

We also used the AI tools to assist with documentation, including:

- Improving the clarity and precision of written documentation.
- Improving wording and sentence structure.
- Reviewing documentation to make it easier to understand.

### Problem Solving

When AI tools were used to suggest solutions to problems, the suggestions were discussed within the team before being implemented. We evaluated the potential advantages and disadvantages of the suggested solutions and considered whether they were appropriate for our project.

This allowed us to use AI as a tool for exploring possible solutions while keeping the final decisions within the team.

## Limitations and Risk
During the second sprint, we experienced several limitations when using AI generated suggestions:

- AI sometimes suggested incorrect or outdated versions of dependencies, such as JaCoCo.
- AI also suggested incompatible versions of GitHub Actions.
- Some suggestions were based on standard GitHub environments and did not account for the fact that our project is hosted on NTNU's GitHub/GitLab environment.
- Because of this, AI generated configuration could not always be used directly and had to be manually checked and adjusted.

These issues showed that AI tools do not always have sufficient context about the project's environment and requirements. Therefore, suggestions involving dependencies, versions, and configuration need to be verified against the relevant documentation before being implemented.

## Reviewing and Verifying AI-Generated Suggestions

AI generated content was never accepted automatically. Suggestions were reviewed by the team before becoming part of the project. For code, this included:

- Reading and understanding the generated code.
- Checking that it followed our project structure.
- Modifying suggestions where necessary.
- Running relevant tests or manually testing the functionality.
- Reviewing changes through our normal pull request process.

For documentation, we verified that AI generated text accurately reflected our project and the team's decisions. During sprint 2, AI assisted documentation was reviewed through pull requests, where incorrect assumptions and unclear or contradictory information were corrected before merging.

## Responsible Use and Reflection

We used AI as a supporting tool rather than a replacement for our own work and decision making. AI generated suggestions were discussed, reviewed, and verified before being included in the project. We remained responsible for understanding the code and documentation we contributed.

Throughout the sprint, we found that AI was useful for increasing productivity and exploring possible solutions. However, issues such as incorrect dependency versions and suggestions that did not fit our development environment showed the importance of not relying on AI blindly.

We found AI to be most useful when combined with our own knowledge, team discussions, and verification.