module ui {
  requires javafx.controls;
  requires javafx.fxml;
  requires core;
  requires persistence;
  requires javafx.graphics;

  opens ui to
      javafx.fxml,
      javafx.graphics;
}
