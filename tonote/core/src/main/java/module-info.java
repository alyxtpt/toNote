module core {
  exports core;
  exports dtos;

  opens core to
      com.google.gson;
  opens security to
      com.google.gson;
}
