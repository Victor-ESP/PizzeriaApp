package pizzeriagatuna.administrador;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class AdministradorPerfilController {

    @FXML
    private AnchorPane anchorPane;
    @FXML
    public void volver() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/administrador/admin-inicio.fxml"));
            Parent vista = loader.load();

            anchorPane.getChildren().clear();

            anchorPane.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
