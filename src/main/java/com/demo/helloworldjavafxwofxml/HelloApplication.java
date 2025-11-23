package com.demo.helloworldjavafxwofxml;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void init() throws Exception {
        System.out.println("Before the App starts.");
        System.out.println(Thread.currentThread().getName());
        Thread.sleep(5000);
    }

    @Override
    public void start(Stage stage) {
        System.out.println(Thread.currentThread().getName());
        // vertical box layout
        VBox root = new VBox();
        // align-items
        root.setAlignment(Pos.CENTER);
        // Spacing between items
        root.setSpacing(20);
        // Create label
        Label text = new Label("");
        // Create buttons
        Button button = new Button("Click Me!");
        Button button1 = new Button("Block");
        // add event listener
        button.setOnAction(_ -> text.setText("Welcome to JavaFX Application!"));
        button1.setOnAction((_) -> {
            // Demonstration on how to block UI.
           System.out.println("UI now blocked");
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Button explicitButton = new Button("Exit Explicitly");
        explicitButton.setOnAction(_ -> Platform.exit());
        // Append controls
        root.getChildren().addAll(text, button, button1, explicitButton);
        // Set scene
        Scene scene = new Scene(root, 350, 300);
        stage.setScene(scene);
        stage.setTitle("JavaFX Application");
        stage.show();
    }

    @Override
    public void stop() {
        System.out.println(Thread.currentThread().getName());
        System.out.println("Closing the application");
    }
}
