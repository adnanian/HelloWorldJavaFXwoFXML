package com.demo.helloworldjavafxwofxml;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // vertical box layout
        VBox root = new VBox();
        // align-items
        root.setAlignment(Pos.CENTER);
        // Spacing between items
        root.setSpacing(20);
        // Create label
        Label text = new Label("");
        // Create button
        Button button = new Button("Click Me!");
        // add event listener
        button.setOnAction(e -> text.setText("Welcome to JavaFX Application!"));
        // Append controls
        root.getChildren().addAll(text, button);
        // Set scene
        Scene scene = new Scene(root, 350, 300);
        stage.setScene(scene);
        stage.setTitle("JavaFX Application");
        stage.show();
    }
}
