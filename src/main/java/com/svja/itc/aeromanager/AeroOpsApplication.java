package com.svja.itc.aeromanager;

import com.svja.itc.aeromanager.core.util.JPAUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AeroOpsApplication extends Application {

    private static final Logger log = LoggerFactory.getLogger(AeroOpsApplication.class);

    @Override
    public void start(Stage stage) throws Exception {
        log.info("Starting AeroOps application");
        FXMLLoader loader = new FXMLLoader(
                AeroOpsApplication.class.getResource("/presentation/main-view.fxml")
        );
        Scene scene = new Scene(loader.load(), 900, 600);

        // Cargar CSS y loguear
        var cssUrl = AeroOpsApplication.class.getResource("/presentation/styles.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
            log.info("CSS global cargado correctamente: {}", cssUrl);
        } else {
            log.error("No se encontró el archivo CSS en /presentation/styles.css");
        }

        stage.setTitle("AeroOps - Airline Management System");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    @Override
    public void stop() {
        log.info("Shutting down AeroOps application");
        JPAUtil.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}