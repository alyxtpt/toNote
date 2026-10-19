# Persistence

## Technology

For this application we have used persistence to store application data. In the first release we had developed a JSON-based persistence module which stored notes and pins. While this was a good enough method for the entry level, it was not a scalable solution for a complete product, as the application could potentially have millions of users with billions of cumulative notes. One main disadvantage with JSON-based persistence is its inability to capture relational data without storing duplicate data or implementing advanced queries manually which requires much work. This motivated our migration to SQLite database, where data is efficiently stored and retrieved via SQL (structured query language).

## Chosen model: Implicit storage

In our application we have chosen to continuously save changes to give it an app-feel. This "implicit storage" method was chosen because of the nature of the app being like a physical notebook, where what you write is that which is stored as well. By requiring users to do less while using the application, it also gets more user-friendly and lets users spend more time and effort on what actually matters: Writing notes. One possible downside is that the application will do frequent writes and reads to the disk, which may reduce longevity of drives or the performance of the application. Additionally, sometimes the "discard unsaved changes" feature is nice to have. However, the impact should be minimal so we would rather have the benefits and accept some losses. One consequence of this model is that we do not need to define our own file format (such as `.docx` for Microsoft Word) for our notes, since we instead store the notes in our own database.

## Alternative model: Document metaphor

We could have gone for a more "document metaphor" approach by requiring the user to save the documents. In practice this means there are two copies of every document: The saved one on disk, and the working one in application. An example of an application using this model is Microsoft Word. However, this will mean that we will have to implement additional quality of life features such as blocking the application on exit if documents are unsaved by prompting to save, which we do not feel is appropriate for this type of application. One possible advantage is the explicit feel of saving: When a user saves, they know that their latest changes have been committed. However, we find this positive benefit to be minimal when compared to the benefits of the implicit storage model.

## Hosted or local storage

Currently, our database is stored locally in the `user.home` directory. This means that local machines can only access their own users, notes and pins. If in the future the application would need collaboration or note sharing across different computers on the internet, the database would need to be hosted and centralized. This can be done for example via Supabase. However, this is outside the scope of the project's three development sprints and will not be pursued.

## Database schema

Our data in the relational database is atomicized as much as possible and the [schema](../../tonote/persistence/src/main/resources/db/schema.sql) is in Boyce-Codd Normal Form (actually 5NF since we have no multivalued dependencies). We have tables for users, notes and pins with foreign keys that allows us to efficiently query data using SQL join queries.

## User settings

Our application does currently not have user preference settings. The reason for this is that the application does not store "session" data, i.e. the application starts fresh on the login screen on every startup. Since user settings are local settings, the most logical option would be to have them stored outside the database somewhere the user can edit them easily (such as the `.tonote` folder). This does not necessarily have to be in JSON either (e.g. `toml`), but since we do not have it in our project, the discussion is left out.
