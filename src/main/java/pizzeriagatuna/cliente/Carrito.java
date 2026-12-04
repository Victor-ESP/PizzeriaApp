package pizzeriagatuna.cliente;

import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import pizzeriagatuna.administrador.Pizza;

public class Carrito {

    @FXML
    private ListView<Pizza> listaCarrito;
    @FXML
    private Label lblTotal;

    @FXML
    public void initialize() {
        listaCarrito.setItems(CarritoServicio.getPizzas());

        listaCarrito.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Pizza pizza, boolean empty) {
                super.updateItem(pizza, empty);
                if (empty || pizza == null) {
                    setText(null);
                } else {
                    setText(String.format("%s — %.2f €", pizza.getNombre(), pizza.getPrecio()));
                }
            }
        });
        CarritoServicio.getPizzas().addListener((ListChangeListener<Pizza>) change -> actualizarTotal());
    }

    private void actualizarTotal() {
        double total = 0.0;
        for (Pizza pizza : CarritoServicio.getPizzas()){
            if(pizza != null){
                total += pizza.getPrecio();
            }
        }
        lblTotal.setText(String.format("Total: %.2f €", total));

    }
}