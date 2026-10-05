# Persistence

## Technology

For this release we have to implement some form for persistence. From last release we had developed a JSON-based persistence module which stored notes and pins. While this is a good enough method for the entry level, it is not a scalable solution for a complete product, as the application can potentially have millions of users with billions of notes. One main disadvantage with the JSON-based is its inability to capture relational data without storing duplicate data or implementing advanced queries manually which requires much work. This motivates our migration to SQLite database, where data is efficiently stored and retrieved via SQL (structured query language).

## Chosen model: Implicit storage

In our application we have chosen to continuously save changes to give it an app-feel. This "implicit storage" method was chosen because of the nature of the app being like a physical notebook, where what you write is that which is stored as well. By requiring users to do less while using the application, it also gets more user-friendly and lets users spend more time and effort on what actually matters: Writing notes. One possible downside is that the application will do frequent writes and reads to the disk, which may reduce longevity of drives or the performance of the application. However, the impact should be minimal so we would rather have the benefits and accept some losses.

## Alternative model: Document metaphor

We could have gone for a more "document metaphor" approach by requiring the user to save the documents. In practice this means there are two copies of every document: The saved one on disk, and the working one in application. However, this will mean that we will have to implement additional quality of life features such as blocking the application on exit if documents are unsaved by prompting to save, which we do not feel is appropriate for this type of application. One possible advantage is the explicit feel of saving: When a user saves, they know that their latest changes have been committed. However, we find this positive benefit to be minimal when compared to the benefits of the implicit storage model.

## Hosted or local storage

Currently, our database is stored locally in the `user.home` directory. This means that local machines can only access their own users, notes and pins. If in the future the application would need collaboration or note sharing across different computers on the internet, the database would need to be hosted and centralized. This can be done for example via Supabase. However, this is outside the scope of the project's three development sprints and will not be pursued. 