package com.example.demo.config;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class JavaFxApplication extends Application {

    private ConfigurableApplicationContext springContext;

    @Override
    public void init() throws Exception {
        // Initialize Spring context before JavaFX starts
        springContext = SpringApplication.run(com.example.demo.SpringFrameworkDemoApplication.class);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load FXML file
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/dtc.fxml"));
        
        // Set Spring context as controller factory so Spring can inject dependencies
        loader.setControllerFactory(springContext::getBean);
        
        Parent root = loader.load();
        
        // Create and configure the scene
        Scene scene = new Scene(root, 1100, 720);
        scene.getStylesheets().add(getClass().getResource("/dtc.css").toExternalForm());
        primaryStage.setTitle("DTC Diagnostic Tool");
        primaryStage.setScene(scene);
        primaryStage.show();
        
        // Ensure application closes properly when window is closed
        primaryStage.setOnCloseRequest(event -> {
            springContext.close();
            Platform.exit();
        });
    }

    @Override
    public void stop() throws Exception {
        // Clean up Spring context when JavaFX application stops
        springContext.close();
    }
}