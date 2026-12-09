package pizzeriagatuna.administrador;

import com.mysql.cj.xdevapi.Table;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;
import java.util.ArrayList;

public class AdminPizzasController {

    @FXML
    private TableView<Pizza> pizzaTable;
    @FXML
    private TableColumn pizzaName, pizzaPrice, pizzaStock, pizzaActions;
    @FXML
    private AnchorPane anchorPane;

    private PizzaDAO pizzaDAO = new PizzaDAO();
    private Pizza pizza = new Pizza();
    ArrayList<Pizza> arrayPizzas = null;



    //inicializamos con el combobox lleno de datos y seleccionamos el primer valor
    public void initialize() {
        //unimos las celdas de la tabla por su id con el dato que las va a ocupar
        pizzaName.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        pizzaPrice.setCellValueFactory(new PropertyValueFactory<>("precio"));
        pizzaStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        pizzaActions.setCellValueFactory(new PropertyValueFactory<>("actions"));


        //este metodo manda actualizar la tabla, tanto ahora como todas las veces que se cambie la opcion del ComboBox
        actualizarTabla();


    }

    private void actualizarTabla() {
        //creamos una lista de arrays que contiene Objetos pizza y la llenamos con el metodo mostrar
        pizza = pizzaDAO.mostrar();
        //utilizamos un metodo que convierte un arrayList en una lista observable, que es la que usa una tabla
        ObservableList<Pizza> listaPizzas = FXCollections.observableArrayList(arrayPizzas);

        // le damos los datos a la tabla
        pizzaTable.setItems(listaPizzas);
    }



    @FXML
    public void newPizza(ActionEvent actionEvent) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/administrador/admin-new-pizza.fxml"));
            Parent vista = loader.load();

            anchorPane.getChildren().clear();

            anchorPane.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
