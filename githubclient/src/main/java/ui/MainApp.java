/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui; // si luego lo mueves al paquete largo, cambia esto

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Usa un FXML que EXISTE en tu proyecto.
        // En tu estructura Sí existe:  /edu/una/lab612/githubclient/primary.fxml
        var root = FXMLLoader.load(
            MainApp.class.getResource("/edu/una/lab612/githubclient/primary.fxml")
        );

        stage.setTitle("GitHub Client");
        stage.setScene(new Scene((Parent) root, 960, 600));
        stage.show();
    }

    // Añade main() para que el plugin o el IDE puedan lanzar la app
    public static void main(String[] args) {
        launch(args);
    }
}
