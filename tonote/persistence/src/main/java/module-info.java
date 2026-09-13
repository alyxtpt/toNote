module persistence {
  requires transitive core;
  requires com.google.gson;

  opens persistence to
      com.google.gson;

  exports persistence;
}
