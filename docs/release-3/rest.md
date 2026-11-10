# toNote REST API

## Overview

This API provides access to **toNote's** backend resources.  
It responds with JSON objects and HTTP status messages.

## Setup

To start the API server, first navigate to the root folder:

```
cd tonote
```

Make sure your local environment is up to date by running the following command:

```
mvn clean install
```

Now you can run the following in your terminal to start the API server:

```
mvn -pl rest spring-boot:run
```

## Base URL

The base url varies between runtimes, since the default 8080 port might be occupied by other processes. The current hostname and port can be found under `user.home/tonote/server.properties`. `user.home` is OS-dependent but represents the [user's home directory](https://docs.oracle.com/javase/8/docs/api/java/lang/System.html). Here is an example of the `server.properties` file:

```
#toNote server info
#Tue Nov 10 13:16:10 CET 2026
hostname=localhost
port=60238
```

You can also find the port in the server terminal on the Jetty startup line:

```
o.s.b.web.embedded.jetty.JettyWebServer : Jetty started on port 60238 (http/1.1) with context path '/'
```

Given this information, the base url would be:

```
http://localhost:60238/tonote
```

# User endpoints

## POST `/login`

### Request body

| Key          | Type   | Description                                       |
| ------------ | ------ | ------------------------------------------------- |
| `"email"`    | String | The email to login with                           |
| `"password"` | char[] | The password of the user with the specified email |

### Example request body (JSON)

```json
{
  "email": "user1@stud.ntnu.no",
  "password": ["p", "a", "s", "s", "w", "o", "r", "d", "1"]
}
```

### Example response (JSON)

```json
{
  "id": 1,
  "email": "user1@stud.ntnu.no",
  "passwordHash": "$31$16$JYH3YkG91EKqyOT1c9QTUWPz1v43CCMXIZjfzi24gXA",
  "createdAt": {
    "seconds": 1767261600,
    "nanos": 0
  },
  "noteList": {
    "notes": [
      {
        "id": 1,
        "title": "Note 1",
        "content": "Content of note 1",
        "createdAt": {
          "seconds": 1767265200,
          "nanos": 0
        },
        "updatedAt": {
          "seconds": 1767265200,
          "nanos": 0
        },
        "authorId": 1
      },
      {
        "id": 2,
        "title": "Note 2",
        "content": "Content of note 2",
        "createdAt": {
          "seconds": 1767355200,
          "nanos": 0
        },
        "updatedAt": {
          "seconds": 1767355200,
          "nanos": 0
        },
        "authorId": 1
      }
    ]
  },
  "pinnedIds": [1],
  "passwordAuthentication": {
    "cost": 16
  }
}
```

## POST `/register`

### Request body

| Key        | Type   | Description                  |
| ---------- | ------ | ---------------------------- |
| "email"    | String | The email to register with   |
| "password" | char[] | The password of the new user |

### Example request body (JSON)

```json
{
  "email": "user1@stud.ntnu.no",
  "password": ["p", "a", "s", "s", "w", "o", "r", "d", "1"]
}
```

### Example response

```java
true
```

# Note endpoints

## POST `/notes`

### Request body

The request body must be decodable by `Gson` to [`core.Note`](../../tonote/core/src/main/java/core/Note.java). The following pseudo-code will generate the example body below:

```java
// Pre-requisites
Gson gson;
User author;

Note note = new Note(author.getId());
note.setTitle("New Note");
note.setContent("This is a new Note");
String body = gson.toJson(note);

// Body is decodable
Note decodedNote = gson.fromJson(body, Note.class);
```

### Example request body (JSON)

```json
{
  "id": 0,
  "title": "New Note",
  "content": "This is a new note",
  "createdAt": {
    "seconds": 1792573487,
    "nanos": 637019800
  },
  "updatedAt": {
    "seconds": 1792573487,
    "nanos": 637019800
  },
  "authorId": 1
}
```

### Example response

```
1
```

## PUT `/notes`

### Request body

The request body must be decodable by `Gson` to [`core.Note`](../../tonote/core/src/main/java/core/Note.java). The following pseudo-code will generate the example body below:

```java
// Pre-requisites
Gson gson;
Note note;

note.setTitle("Updated note");
note.setContent("This is an updated note");
String body = gson.toJson(note);

// Body is decodable
Note decodedNote = gson.fromJson(body, Note.class);
```

### Example request body (JSON)

```json
{
  "id": 1,
  "title": "Updated note",
  "content": "This is an updated note",
  "createdAt": {
    "seconds": 1792573487,
    "nanos": 637019800
  },
  "updatedAt": {
    "seconds": 1792574487,
    "nanos": 637019800
  },
  "authorId": 1
}
```

### Example response

```java
true
```

## DELETE `/notes`

### Request body

The request body must be decodable by `Gson` to [`core.Note`](../../tonote/core/src/main/java/core/Note.java). The following pseudo-code will generate the example body below:

```java
// Pre-requisites
Gson gson;
Note note;

String body = gson.toJson(note);

// Body is decodable
Note decodedNote = gson.fromJson(body, Note.class);
```

### Example request body (JSON)

```json
{
  "id": 1,
  "title": "Note to delete",
  "content": "This note will be deleted",
  "createdAt": {
    "seconds": 1792573487,
    "nanos": 637019800
  },
  "updatedAt": {
    "seconds": 1792573487,
    "nanos": 637019800
  },
  "authorId": 1
}
```

# Pin endpoints

## POST `/pins`

### Request body

| Key        | Type   | Description                               |
| ---------- | ------ | ----------------------------------------- |
| `"userId"` | String | The id of the user that is pinning a note |
| `"noteId"` | String | The id of the note to pin                 |

### Example request body (JSON)

```json
{
  "userId": 1,
  "noteId": 2
}
```

### Example response

```java
true
```

## DELETE `/pins`

### Request body

| Key        | Type   | Description                                 |
| ---------- | ------ | ------------------------------------------- |
| `"userId"` | String | The id of the user that is unpinning a note |
| `"noteId"` | String | The id of the note to unpin                 |

### Example request body (JSON)

```json
{
  "userId": 1,
  "noteId": 2
}
```

### Example response

```java
true
```
