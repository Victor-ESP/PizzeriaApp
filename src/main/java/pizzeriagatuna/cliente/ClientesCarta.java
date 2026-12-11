package pizzeriagatuna.cliente;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.TilePane;
import pizzeriagatuna.administrador.Pizza;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class ClientesCarta {

    @FXML
    private TilePane tilePane;
    @FXML
    private AnchorPane anchorPane;

    @FXML
    public void initialize() {
        // Ejemplo de prueba inicial (luego puedes llamar a mostrarPizzas(listaDesdeBD))
        List<Pizza> pizzas = List.of(
                new Pizza("Margherita", 9.50, 50,"", "/imagenes/margherita.png"),
                new Pizza("Pepperoni", 11.00, 50,"", "/imagenes/pepperoni.png"),
                new Pizza("Cuatro Quesos", 11.50, 50,"", "/imagenes/cuatro-quesos.png"),
                new Pizza("Margherita", 9.50,50,"", "/imagenes/margherita.png"),
                new Pizza("Pepperoni", 11.00, 50,"", "/imagenes/pepperoni.png"),
                new Pizza("Cuatro Quesos", 11.50, 50,"", "/imagenes/cuatro-quesos.png"),
                new Pizza("Margherita", 9.50,50,"", "/imagenes/margherita.png"),
                new Pizza("Pepperoni", 11.00, 50,"", "/imagenes/pepperoni.png"),
                new Pizza("Cuatro Quesos", 11.50, 50,"", "/imagenes/cuatro-quesos.png")
        );
        mostrarPizzas(pizzas);
    }

    public void mostrarPizzas(List<Pizza> pizzas) {
        tilePane.getChildren().clear(); // Evita duplicados si recargas el menú

        for (Pizza pizza : pizzas) {
            try {
                FXMLLoader loader = new FXMLLoader(
                        Objects.requireNonNull(
                                getClass().getResource("/vistas/cliente/pizza-card.fxml"),
                                "No se encontró /vistas/cliente/pizza-card.fxml"
                        )
                );
                Parent tarjeta = loader.load();

                PizzaCardController controller = loader.getController();
                controller.setDatos(pizza);

                tilePane.getChildren().add(tarjeta);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    public void irAlCarrito(ActionEvent actionEvent) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/cliente/cliente-carrito.fxml"));
            Parent vista = loader.load();

            anchorPane.getChildren().clear();
            anchorPane.getChildren().add(vista);
        } catch (IOException ignored) {
        }
    }
}
