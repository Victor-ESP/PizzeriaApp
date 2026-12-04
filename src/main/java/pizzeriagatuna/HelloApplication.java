package pizzeriagatuna;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/vistas/cliente/cliente-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Pizzeria Gatuna!");
        stage.setScene(scene);
        stage.setResizable(false);
        //forma de añadir un icono a la app
        try (InputStream iconStream = HelloApplication.class.getResourceAsStream("/imagenes/pizza.png")) {
            if (iconStream != null) {
                stage.getIcons().add(new Image(iconStream));
            }
        }
        stage.show();
    }
}
