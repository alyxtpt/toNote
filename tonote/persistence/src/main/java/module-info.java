module persistence {
  requires transitive core;
  requires java.sql;

  opens persistence to
      com.google.gson;

  exports persistence;
}
