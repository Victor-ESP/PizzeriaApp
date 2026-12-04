package pizzeriagatuna.cliente;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import pizzeriagatuna.administrador.Pizza;

public class CarritoServicio {

    @FXML
    private ListView listaCarrito;

    private static final ObservableList<Pizza> pizzasEnCarrito = FXCollections.observableArrayList();

    private CarritoServicio() {
    }

    public static ObservableList<Pizza> getPizzas() {
        return pizzasEnCarrito;
    }

    @FXML
    public static void agregarPizza(Pizza pizza) {
        if (pizza != null) {
            pizzasEnCarrito.add(pizza);
        }
    }

    public static void limpiar() {
        pizzasEnCarrito.clear();
    }
}