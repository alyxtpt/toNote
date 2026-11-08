# Our application: toNote

## What is toNote?

toNote is a digital note-taking application that allows you to capture, organize, and share your ideas, research, and plans across all your devices, while also providing functionality for organizing and quickly finding previously created notes. Notes can be pinned when they are particularly important, making them easier to access from the main page. Overall, toNote is intended to be a simple but useful application where the primary focus is on creating, organizing, and accessing notes efficiently, while still providing the basic user functionality expected from a modern application.

![Mainscreen](../docs/assets/wireframetonote.png)

## Core features of toNote

- **Login and registration**
  - When you start the app you have the option to log in to your account, or sign up with a new one
  - Each user's notes will be associated with their account, ensuring that users have access to their own notes across devices
- **Notes overview**
  - The main page of the application will display an overview of the notes belonging to the currently logged-in user
  - Each note will provide a short overview of its contents, such as its title and the beginning of its text
  - The user will be able to view a note's complete contents by clicking on it
  - Notes will be displayed in a clear and organized manner so that the user can easily find the information they are looking for
  - Pinned notes are given a distinct position and appearance, making important notes easier to access
  - From the overview, users will be able to create new notes, open existing notes, and access other functionality related to managing their notes
- **Note creation**
  - Users will be able to create new notes through the application, which will contain at least a title and a body containing the user's content
  - Users will also be able to edit existing notes after they have been created, allowing information to be corrected, updated, or expanded
  - Changes made to a note should be revertable with a "undo" button, so that users do not accidentaly delete, overwrite or wrongfully edit their notes
  - Changes made to a note should otherwise be saved, for when the note is accessed later
  - The application will provide basic text formatting, allowing users to format their notes rather than being limited to plain text
- **Folders and labels**
  - Users will be able to organize their notes using folders and labels
  - Folders can be used to separate notes related to school, work, or personal projects, providing a clear structure for a user's notes
  - Labels can be used to describe what a note is about, or otherwise highlight spesific notes in different ways
  - In tandem, these functions allow users to freely organize their notes in a multitude of ways
- **Search, sorting, and filtering**
  - A search bar will allow users to quickly find specific notes by taking the title, text, or labels of a note into consideration
  - Users will also be able to sort and filter their notes based on criteria such as title, creation date, recently edited, labels, etc.
  - Together, these features will make it easier to navigate and manage a large collection of notes
- **Favorites**
  - Users will be able to pin notes that are particularly important or frequently used
  - Pinned notes will be visually distinguishable from regular notes and can be displayed prominently in the notes overview
  - Users will be able to unpin a note whenever it is no longer considered important
  - Pinning therefore provides users with a simple way of keeping frequently accessed notes readily available without having to reorganize their folders
- **Sharing notes**
  - Users will be able to share individual notes with other users
  - Different levels of access could potentially be implemented, such as allowing a user to only view a note or giving them permission to edit it
  - Changes made to a shared note will be synchronized so that users can access the most recent version of the note
- **Synchronization**
  - Users will be able to access and work on their notes from any device as long as they're logged in
  - Synchronization will ensure that changes made on one device are reflected on the user's other devices
  - Changes to existing notes, folders, labels, and pinned notes should similarly be reflected across devices
  - This allows users to use toNote as a single, consistent collection of notes, and ensures that users can access their up-to-date notes regardless of which device they are using
- **Profile management and user settings**
  - Users will have access to a profile or settings page where they can manage their account
  - Basic profile information, such as the username and potentially a profile picture, can be viewed and changed
  - Users will be able to manage account-related settings, such as changing their password
  - The settings page can also contain application preferences, such as notification preferences or the appearance of the application
  - Users will also be able to log out of their account from this area

> **NB:** Note that the "Core Features" described above do not necessarily represent our **actual** final product, but rather our **envisioned** final product. Following the iterative approach of **Scrum**, we prioritize user testing and feedback cycles, allowing the application and its features to evolve incrementally in response to user needs.

## Project diagrams

### Package diagram

![Package Diagram](../docs/assets/diagrams/images/packageDiagram.png)

### Core class diagram

![Core class Diagram](../docs/assets/diagrams/images/classDiagramCore.png)

## User Stories

### User story 1: Writing and saving notes

I just found a grand discovery but I tend to forget great ideas quickly. To solve this issue, I decide to use toNote.

> **As a user, I want to write text notes, so that I can review them at a later time.**

#### Acceptance criteria

- The user can write notes
- The user can save notes
- The user can read previously written and saved notes

![User story 1](../docs/assets/diagrams/images/seqDiagramUS1.png)

### User story 2: Pinning notes

After a while, I have written down lots of great ideas and even reminders, but toNote is starting to get messy and I need an easy way to find my most important notes.

> **As a user, I want to pin notes, so that I can easily access my most important notes.**

#### Acceptance criteria

- The user can pin notes
- The user can find pinned notes easily

![User story 2](../docs/assets/diagrams/images/seqDiagramUS2.png)

### User story 3: Administering an account

Me and my brother are sharing the same family computer and we are both avid users of toNote, but I would to keep our notes separate.

> **As a user, I want to be able to register and login to an account, so that I can administer my own notes**

#### Acceptance criteria

- The user can register with email and password
- The user can login to their account
- The user can logout from their account
- The user can only see and manage the logged in account's notes

![User story 3](../docs/assets/diagrams/images/seqDiagramUS3.png)

### User story 4: Searching, filtering and sorting

After some time, I realized that I had some old note contents I wanted to look at again, but they are so far down that they are impossible to find.

> **As a user, I want to be able to search, filter and sort my notes, so that my notes become easier to find**

#### Acceptance criteria

- The user can search for notes by title and content
- The user can filter notes by created or updated before, after and during dates
- The user can sort notes by title, creation time and update time
- The user can sort in both ascending and descending order