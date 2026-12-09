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

public class RegistroController {
    @FXML
    private TextField txtNombre, txtUsuario, txtEmail, txtContrasena, txtConfirmacion;

    UsuarioDAO usuarioDAO = new UsuarioDAO();

    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    @FXML
    protected void volverInicio(ActionEvent actionEvent) throws IOException {

        //aquí se especifica el xml que se va a abrir
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/vistas/comun/inicio-view.fxml"));
        //creamos la escena y le damos un tamaño
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
        stage.setTitle("Pizzeria Gatuna!");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    @FXML
    protected void registrarUsuario(ActionEvent actionEvent) throws SQLException, IOException {
        String nombre = txtNombre.getText();
        String usuario = txtUsuario.getText();
        String email = txtEmail.getText();
        String password = txtContrasena.getText();
        String confirmacion = txtConfirmacion.getText();
        if(txtNombre.getText().isEmpty() || txtEmail.getText().isEmpty() || txtUsuario.getText().isEmpty()
            || txtContrasena.getText().isEmpty() || txtConfirmacion.getText().isEmpty()){

            alert.setTitle("Error");
            alert.setContentText("Debes rellenar todos los campos");
            alert.showAndWait();

            return;
        }

        if(!password.equals(confirmacion)){

            alert.setTitle("Error");
            alert.setContentText("Las dos contraseñas no coinciden");
            alert.showAndWait();
            return;
        }

        if(usuarioDAO.buscarPorUsuario(usuario) != null){

            alert.setTitle("Error");
            alert.setContentText("El nombre de usuario ya existe");
            alert.showAndWait();
            return;
        }

        if (!email.contains("@") || !email.endsWith(".com")){

            alert.setTitle("Error");
            alert.setContentText("El email debe tener un formato válido. \nusuario@usuario.com");
            alert.showAndWait();
            return;
        }

        if(usuarioDAO.buscarPorEmail(email) != null){

            alert.setTitle("Error");
            alert.setContentText("El email ya está en uso");
            alert.showAndWait();
            return;
        }

        Usuario user = new Usuario(nombre, usuario, email, password, "cliente", true);

        if(!UsuarioDAO.insertar(user)){

            alert.setTitle("Error");
            alert.setContentText("No ha podido registrarse al usuario");
            alert.showAndWait();
            return;
        } else{
            alert.setTitle("Felicidades, cliente");
            alert.setContentText("Usuario registrado con éxito");
            alert.showAndWait();
        }



        //aquí se especifica el xml que se va a abrir
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/vistas/comun/inicio-view.fxml"));
        //creamos la escena y le damos un tamaño
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage) ((Node) (actionEvent.getSource())).getScene().getWindow();
        stage.setTitle("Pizzeria Gatuna!");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();


    }


}
