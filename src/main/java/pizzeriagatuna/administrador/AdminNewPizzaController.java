package pizzeriagatuna.administrador;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class AdminNewPizzaController {

    @FXML
    public TextField txtPizzaName, txtPizzaDescription;
    public Spinner<Double> spinnerPrecio;

    public PizzaDAO pizzaDAO = new PizzaDAO();
    public Pizza pizza = null;

    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    public void subirPizza(ActionEvent actionEvent) throws SQLException {

        String nombre = txtPizzaName.getText();
        String descripcion = txtPizzaDescription.getText();
        double precio = spinnerPrecio.getValue();
        //Hay que continuar con la ruta, hay que averiguar como introducir una imagen desde un botón para mandarla al constructor
        String ruta = "";

        if (txtPizzaName.getText().isEmpty() || txtPizzaDescription.getText().isEmpty()) {

            alert.setTitle("Error");
            alert.setContentText("Debes rellenar todos los campos");
            alert.showAndWait();

            return;
        }

        if (pizzaDAO.buscarPorNombre(nombre) == null) {
            alert.setTitle("Error");
            alert.setContentText("Ya existe una pizza con ese nombre");
            alert.showAndWait();

            return;
        }

        pizza = new Pizza(nombre, precio, 50, descripcion, ruta);


    }
}
