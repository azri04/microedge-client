package io.github.azri04;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

@Singleton
public class MainController {

    @Inject
    MyService service;

    @FXML
    private Label label;

    @FXML
    public void initialize() {
        label.setText(service.getMessage());
    }
}
