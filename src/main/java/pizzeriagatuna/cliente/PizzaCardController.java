package pizzeriagatuna.cliente;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import pizzeriagatuna.administrador.Pizza;

import java.io.InputStream;

public class PizzaCardController {

    @FXML private ImageView imgPizza;
    @FXML private Label lblNombre;
    @FXML private Label lblPrecio;
    @FXML private Button btnAnadir;

    private Pizza pizzaActual;

    public void setDatos(Pizza pizza) {
        this.pizzaActual = pizza;
        lblNombre.setText(pizza.getNombre());
        lblPrecio.setText(String.format("%.2f €", pizza.getPrecio()));

        String rutaImg = pizza.getRutaProductoImagen();
        if (rutaImg != null && !rutaImg.isBlank()) {
            try (InputStream is = getClass().getResourceAsStream(rutaImg)) {
                if (is != null) {
                    imgPizza.setImage(new Image(is));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void onAnadirCarrito() {
        if (pizzaActual != null) {
            CarritoServicio.agregarPizza(pizzaActual);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText(pizzaActual.getNombre() + " añadida al carrito.");
            alert.showAndWait();
        }
    }
}