package pizzeriagatuna.administrador;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import pizzeriagatuna.comun.HelloController;

import java.io.IOException;

public class AdministradorController {

    public static String userName = HelloController.userName;

    @FXML
    private VBox drawer = new VBox();
    FontIcon icono = new FontIcon(FontAwesomeSolid.HOME);
    FontIcon iconoSegundo = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);
    FontIcon iconoTercero = new FontIcon(FontAwesomeSolid.USER_FRIENDS);
    FontIcon iconoCuarto = new FontIcon(FontAwesomeSolid.SHOPPING_CART);
    FontIcon iconoQuinto = new FontIcon(FontAwesomeSolid.LIST);
    FontIcon iconoSexto = new FontIcon(FontAwesomeSolid.SIGN_OUT_ALT);


    @FXML
    Button inicio, segundo, tercero, cuarto, quinto, sexto;

    @FXML
    Label labelUsuario;

    @FXML
    private StackPane contenedorContenido;

    @FXML
    public void initialize() {

        labelUsuario.setText("Bienvenido, " + userName);

        icono.setIconSize(18);
        icono.setIconColor(Color.WHITE);

        iconoSegundo.setIconSize(18);
        iconoSegundo.setIconColor(Color.WHITE);

        iconoTercero.setIconSize(18);
        iconoTercero.setIconColor(Color.WHITE);

        iconoCuarto.setIconSize(18);
        iconoCuarto.setIconColor(Color.WHITE);

        iconoQuinto.setIconSize(18);
        iconoQuinto.setIconColor(Color.WHITE);

        iconoSexto.setIconSize(18);
        iconoSexto.setIconColor(Color.WHITE);

        inicio.setGraphic(icono);
        segundo.setGraphic(iconoSegundo);
        tercero.setGraphic(iconoTercero);
        cuarto.setGraphic(iconoCuarto);
        quinto.setGraphic(iconoQuinto);
        sexto.setGraphic(iconoSexto);



    }

    @FXML
    public void mostrarDrawer(javafx.event.ActionEvent actionEvent) {

        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);

    }

    private void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            contenedorContenido.getChildren().clear();

            contenedorContenido.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @FXML
    private void mostrarInicio() {

        cargarVista("/vistas/administrador/admin-inicio.fxml");
    }

    @FXML
    private void mostrarPizza() {

        cargarVista("/vistas/administrador/admin-pizzas.fxml");
    }
    @FXML
    private void mostrarClientes() {

        cargarVista("/vistas/administrador/admin-clientes.fxml");
    }
    @FXML
    private void mostrarClientesTop() {

        cargarVista("/vistas/administrador/admin-clientes-top.fxml");
    }
    @FXML
    private void mostrarPedidos() {

        cargarVista("/vistas/administrador/admin-pedidos.fxml");
    }

    //Propiedad: onMouseClicked en el StackPane principal
    public void cerrarDrawer(MouseEvent mouseEvent) {

        if (drawer.isVisible()) {

            drawer.setVisible(false);
        }
    }
    @FXML
    public void cerrarSesion(javafx.event.ActionEvent actionEvent) throws IOException {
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
    public void perfil(ActionEvent actionEvent) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/administrador/ajustes-perfil.fxml"));
            Parent vista = loader.load();

            contenedorContenido.getChildren().clear();

            contenedorContenido.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
