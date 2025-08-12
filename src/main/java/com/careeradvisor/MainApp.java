
package com.careeradvisor;

import com.careeradvisor.util.DbUtils;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.nio.file.Path;

public class MainApp extends Application {
    public static String JDBC_URL;

    @Override
    public void start(Stage primaryStage) throws Exception {
        Path db = DbUtils.ensureDatabase("/career_db.sqlite", ".careeradvisor");
        JDBC_URL = "jdbc:sqlite:" + db.toAbsolutePath().toString();

        Parent root = FXMLLoader.load(getClass().getResource("/fxml/login.fxml"));
        primaryStage.setTitle("Career Advisor");
        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/css/dark-theme.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setWidth(900);
        primaryStage.setHeight(650);
        primaryStage.show();
    }

    public static void main(String[] args) { launch(args); }
}
