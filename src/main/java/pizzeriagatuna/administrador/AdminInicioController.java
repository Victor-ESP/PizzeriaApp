package pizzeriagatuna.administrador;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import pizzeriagatuna.comun.HelloController;
import pizzeriagatuna.comun.Usuario;
import pizzeriagatuna.comun.UsuarioDAO;
import pizzeriagatuna.pedidos.PedidoDAO;

import java.sql.SQLException;

public class AdminInicioController {

    public static String userName = HelloController.userName;
    @FXML
    public Label totalPizzas, numeroClientes, pizzasVendidas, dineroGanado;

    @FXML
    Label labelUsuario;

    PizzaDAO pizzaDAO = new PizzaDAO();
    UsuarioDAO usuarioDAO = new UsuarioDAO();
    PedidoDAO pedidoDAO = new PedidoDAO();

    @FXML
    public void initialize() throws SQLException {

        labelUsuario.setText("Bienvenido, " + userName);
        totalPizzas.setText(pizzaDAO.getPizzasListadas());
        numeroClientes.setText(usuarioDAO.getTotalClientes());
        pizzasVendidas.setText(pedidoDAO.getPizzasVendidas());
        dineroGanado.setText(pedidoDAO.getDineroGanado());
    }
}
