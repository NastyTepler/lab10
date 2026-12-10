package app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CalculatorApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/calculator.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 300, 400);

        stage.setTitle("Calculator");
        stage.setMinWidth(250);
        stage.setMinHeight(350);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}