package co.edu.poli.Parcial3;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {

    private static Scene scene;

    private static Parent loadFXML(String name) throws IOException {
        if (!name.endsWith(".fxml")) {
            name += ".fxml";
        }
        String path = "/co/edu/poli/Parcial3/" + name;
        URL url = App.class.getResource(path);
        if (url == null) {
            throw new IllegalStateException("No se encontró el FXML: " + path);
        }
        return new FXMLLoader(url).load();
    }

    public static void setRoot(String name) throws IOException {
        scene.setRoot(loadFXML(name));
    }

    @Override
    public void start(Stage stage) throws Exception {
        scene = new Scene(loadFXML("primary"), 1000, 600);
        stage.setTitle("Parcial 3 - Streaming");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
