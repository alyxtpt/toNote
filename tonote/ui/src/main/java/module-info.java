module ui {
  requires javafx.controls;
  requires javafx.fxml;
  requires core;
  requires persistence;

  opens ui to
      javafx.fxml,
      javafx.graphics;
}
