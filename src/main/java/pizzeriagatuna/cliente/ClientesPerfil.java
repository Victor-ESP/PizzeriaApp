package pizzeriagatuna.cliente;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import pizzeriagatuna.comun.HelloController;
import pizzeriagatuna.comun.Usuario;
import pizzeriagatuna.comun.UsuarioDAO;

import java.io.IOException;
import java.sql.SQLException;

public class ClientesPerfil {


    @FXML
    private AnchorPane anchorPane;
    @FXML
    private TextField txtNombre, txtUsuario, txtEmail, txtContrasena;

    UsuarioDAO usuarioDAO = new UsuarioDAO();
    public static String userName = HelloController.userName;

    Alert alert = new Alert(Alert.AlertType.INFORMATION);


    public void initialize() throws SQLException {
        Usuario usuario = usuarioDAO.buscarPorUsuario(userName);
        txtNombre.setText(usuario.getNombre());
        txtUsuario.setText(usuario.getUsuario());
        txtContrasena.setText(usuario.getContrasena());
        txtEmail.setText(usuario.getEmail());
    }


    public void volver(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/cliente/cliente-inicio.fxml"));
            Parent vista = loader.load();

            anchorPane.getChildren().clear();

            anchorPane.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void actualizarUsuario(ActionEvent actionEvent) throws SQLException, IOException {
        String nombre = txtNombre.getText();
        String usuario = txtUsuario.getText();
        String email = txtEmail.getText();
        String password = txtContrasena.getText();
        if(txtNombre.getText().isEmpty() || txtEmail.getText().isEmpty() || txtUsuario.getText().isEmpty()
                || txtContrasena.getText().isEmpty()){

            alert.setTitle("Error");
            alert.setContentText("Debes rellenar todos los campos");
            alert.showAndWait();

            return;
        }

        if (!email.contains("@") || !email.endsWith(".com")){

            alert.setTitle("Error");
            alert.setContentText("El email debe tener un formato válido. \nusuario@usuario.com");
            alert.showAndWait();
            return;
        }

        Usuario user = new Usuario(nombre, usuario, email, password, "cliente", true);

        Usuario usuario2 = usuarioDAO.buscarPorUsuario(userName);

        if(!UsuarioDAO.modificar(user, usuario2)){

            alert.setTitle("Error");
            alert.setContentText("No se ha podido modificar el usuario");
            alert.showAndWait();
            return;
        } else{

            alert.setTitle("Felicidades, cliente");
            alert.setContentText("Usuario modificado con éxito");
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
