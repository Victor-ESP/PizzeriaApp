package pizzeriagatuna.comun;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class HelloController {

    @FXML
    private TextField usuario, contrasena;

    public static String userName = "";

    UsuarioDAO usuarioDAO = new UsuarioDAO();

    Alert alert = new Alert(Alert.AlertType.INFORMATION);


    @FXML
    protected void registrarse(ActionEvent actionEvent) throws IOException {
        //aquí se especifica el xml que se va a abrir
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/vistas/comun/registro-view.fxml"));
        //creamos la escena y le damos un tamaño
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
        stage.setTitle("Pizzeria Gatuna!");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    @FXML
    protected void logIn(ActionEvent actionEvent) throws SQLException, IOException {
        String usuarioOEmail = usuario.getText();
        String password = contrasena.getText();
        Usuario user = null;

        if(usuario.getText().isEmpty() || contrasena.getText().isEmpty()){

            alert.setTitle("Error");
            alert.setContentText("Debes rellenar todos los campos");
            alert.showAndWait();

            return;
        }

        if(usuarioDAO.buscarPorEmail(usuarioOEmail) == null &&
                usuarioDAO.buscarPorUsuario(usuarioOEmail) == null){

            alert.setTitle("Error");
            alert.setContentText("Nombre de usuario o email no encontrado");
            alert.showAndWait();

            return;
        };
        user = usuarioDAO.login(usuarioOEmail, password);
        //Guardo el usuario aquí para usarlo más adelante
        userName = user.getUsuario();

        if(user == null){

            alert.setTitle("Error");
            alert.setContentText("Usuario o contraseña incorrectos");
            alert.showAndWait();

            return;
        };

        if(user.getTipo().equals("propietario")) {



            //aquí se especifica el xml que se va a abrir
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/vistas/administrador/administrador-view.fxml"));
            //creamos la escena y le damos un tamaño
            Scene scene = new Scene(fxmlLoader.load(), 600, 400);
            Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
            stage.setTitle("Pizzeria Gatuna!");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        }
        if(user.getTipo().equals("cliente")) {

            //aquí se especifica el xml que se va a abrir
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/vistas/cliente/cliente-view.fxml"));
            //creamos la escena y le damos un tamaño
            Scene scene = new Scene(fxmlLoader.load(), 600, 400);
            Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
            stage.setTitle("Pizzeria Gatuna!");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        }
    }
}
