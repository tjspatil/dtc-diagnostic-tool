package com.example.demo;

import com.example.demo.config.JavaFxApplication;
import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringFrameworkDemoApplication {

    public static void main(String[] args) {
        // Launch JavaFX application (which will also start Spring)
        Application.launch(JavaFxApplication.class, args);
    }
}