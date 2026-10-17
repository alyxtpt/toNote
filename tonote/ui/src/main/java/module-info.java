module ui {
  requires javafx.controls;
  requires javafx.fxml;
  requires core;
  requires persistence;
  requires java.net.http;
  requires javafx.graphics;
  requires javafx.base;
  requires com.google.gson;

  opens ui to
      javafx.fxml,
      javafx.graphics;
}
