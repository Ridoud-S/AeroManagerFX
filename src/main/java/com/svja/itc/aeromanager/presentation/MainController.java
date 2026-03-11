package com.svja.itc.aeromanager.presentation;

import com.svja.itc.aeromanager.AeroOpsApplication;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MainController {

    private static final Logger log = LoggerFactory.getLogger(MainController.class);

    public void openAircraftView() {
        openWindow("/presentation/aircraft-view.fxml", "Aircraft Management", 1000, 650);
    }

    public void openFlightView() {
        openWindow("/presentation/flight-view.fxml", "Flight Management", 1200, 750);
    }

    public void openAirportView() {
        openWindow("/presentation/airport-view.fxml", "Airport Management", 1050, 650);
    }

    private void openWindow(String fxmlPath, String title, int width, int height) {
        try {
            var url = AeroOpsApplication.class.getResource(fxmlPath);
            if (url == null) {
                log.error("FXML not found at path: {}", fxmlPath);
                return;
            }
            FXMLLoader loader = new FXMLLoader(url);
            Stage stage = new Stage();
            stage.setTitle(title);
            Scene scene = new Scene(loader.load(), width, height);

            // Load CSS stylesheet
            String css = AeroOpsApplication.class.getResource("/presentation/styles.css").toExternalForm();
            scene.getStylesheets().add(css);

            stage.setScene(scene);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.show();
        } catch (Exception e) {
            log.error("Error opening window: {}", title, e);
        }
    }
}