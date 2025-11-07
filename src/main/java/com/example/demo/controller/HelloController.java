package com.example.demo.controller;

import com.example.demo.service.GreetingService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HelloController {

    @Autowired
    private GreetingService greetingService;

    @FXML
    private Label welcomeLabel;

    @FXML
    private TextField nameTextField;

    @FXML
    private Button greetButton;

    @FXML
    private Label greetingLabel;

    @FXML
    private void initialize() {
        // This method runs after FXML is loaded
        welcomeLabel.setText(greetingService.getWelcomeMessage());
    }

    @FXML
    private void onGreetButtonClick() {
        String name = nameTextField.getText();
        if (name.trim().isEmpty()) {
            name = "World";
        }
        String greeting = greetingService.getGreeting(name);
        greetingLabel.setText(greeting);
    }
}