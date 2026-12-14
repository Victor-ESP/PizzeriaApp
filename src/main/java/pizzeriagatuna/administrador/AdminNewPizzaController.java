package pizzeriagatuna.administrador;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;

import javafx.stage.FileChooser;
import javafx.stage.Window;

import java.io.File;
import java.sql.SQLException;

public class AdminNewPizzaController {

    @FXML
    public TextField txtPizzaName, txtPizzaDescription;
    @FXML
    public Spinner<Double> spinnerPrecio;

    public PizzaDAO pizzaDAO = new PizzaDAO();
    public Pizza pizza = null;

    private String rutaImagen = "";

    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    public void initialize(){
        SpinnerValueFactory.DoubleSpinnerValueFactory factoryPrecio =
                new SpinnerValueFactory.DoubleSpinnerValueFactory(0.0, 100.0, 10.0, 0.25);

        spinnerPrecio.setValueFactory(factoryPrecio);
    }


    public void subirPizza(ActionEvent actionEvent) throws SQLException {

        String nombre = txtPizzaName.getText();
        String descripcion = txtPizzaDescription.getText();
        double precio = spinnerPrecio.getValue();

        if (txtPizzaName.getText().isEmpty() || txtPizzaDescription.getText().isEmpty()) {

            alert.setTitle("Error");
            alert.setContentText("Debes rellenar todos los campos");
            alert.showAndWait();

            return;
        }

        if (pizzaDAO.buscarPorNombre(nombre) != null) {
            alert.setTitle("Error");
            alert.setContentText("Ya existe una pizza con ese nombre");
            alert.showAndWait();

            return;
        }

        pizza = new Pizza(nombre, precio, 50, descripcion, rutaImagen);

        if(!pizzaDAO.subirPizza(pizza)){
            alert.setTitle("Error");
            alert.setContentText("No se ha podido añadir la nueva pizza");
            alert.showAndWait();

            return;
        }else {
            alert.setTitle("Éxito");
            alert.setContentText("La pizza ha sido añadida con éxito");
            alert.showAndWait();
        }



    }

    @FXML
    public void elegirImagen(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Selecciona una imagen para la pizza");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg", "*.webp")
        );

        Window ventana = ((Node) actionEvent.getSource()).getScene().getWindow();
        File archivo = fileChooser.showOpenDialog(ventana);

        if (archivo != null) {
            // Guarda la ruta del archivo seleccionado en tu equipo
            rutaImagen = archivo.getAbsolutePath();
        }
    }


}
