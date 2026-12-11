package pizzeriagatuna.administrador;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.util.Callback;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class AdminPizzasController {

    @FXML
    private TableView<Pizza> pizzaTable;
    @FXML
    private TableColumn<Pizza, String> pizzaName;
    @FXML
    private TableColumn<Pizza, Double> pizzaPrice;
    @FXML
    private TableColumn<Pizza, Integer> pizzaStock;
    @FXML
    private TableColumn<Pizza, Void> pizzaActions;
    @FXML
    private AnchorPane anchorPane;

    private PizzaDAO pizzaDAO = new PizzaDAO();
    private Pizza pizza = new Pizza();
    ArrayList<Pizza> arrayPizzas = null;



    //inicializamos con el combobox lleno de datos y seleccionamos el primer valor
    public void initialize() throws SQLException {
        //unimos las celdas de la tabla por su id con el dato que las va a ocupar
        pizzaName.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        pizzaPrice.setCellValueFactory(new PropertyValueFactory<>("precio"));
        pizzaStock.setCellValueFactory(new PropertyValueFactory<>("stock"));

        configurarColumnaAcciones();
        //este metodo manda actualizar la tabla, tanto ahora como todas las veces que se cambie la opcion del ComboBox
        actualizarTabla();

        pizzaTable.setEditable(false);

        for (TableColumn<Pizza, ?> columna : pizzaTable.getColumns()) {
            columna.setResizable(false);
            columna.setSortable(false);
            columna.setReorderable(false);
        }


    }

    private void configurarColumnaAcciones() {
        Callback<TableColumn<Pizza, Void>, TableCell<Pizza, Void>> cellFactory = param -> new TableCell<>() {

            private final Button btnModificar = new Button("\uD83D\uDCDD");
            private final Button btnEliminar = new Button("❌");
            private final HBox contenedor = new HBox(8, btnModificar, btnEliminar);

            {
                contenedor.setAlignment(Pos.CENTER);

                btnModificar.setOnAction(event -> {
                    Pizza pizzaSeleccionada = getTableView().getItems().get(getIndex());
                    modificarPizza(pizzaSeleccionada);
                });

                btnEliminar.setOnAction(event -> {
                    Pizza pizzaSeleccionada = getTableView().getItems().get(getIndex());
                    eliminarPizza(pizzaSeleccionada);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(contenedor);
                }
            }
        };

        pizzaActions.setCellFactory(cellFactory);
    }

    private void modificarPizza(Pizza pizza) {
        System.out.println("Modificar: " + pizza.getNombre());
    }

    private void eliminarPizza(Pizza pizza) {
        System.out.println("Eliminar: " + pizza.getNombre());
    }

    private void actualizarTabla() throws SQLException {
        //creamos una lista de arrays que contiene Objetos pizza y la llenamos con el metodo mostrar
        arrayPizzas = pizzaDAO.mostrar();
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
