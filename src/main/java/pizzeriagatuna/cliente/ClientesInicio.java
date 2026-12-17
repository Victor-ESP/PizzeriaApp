package pizzeriagatuna.cliente;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import pizzeriagatuna.administrador.PizzaDAO;
import pizzeriagatuna.comun.HelloController;
import pizzeriagatuna.comun.UsuarioDAO;
import pizzeriagatuna.pedidos.PedidoDAO;

import java.sql.SQLException;

public class ClientesInicio {

    public static String userName = HelloController.userName;

    @FXML
    public Label pizzasPedidas, numPedidos, totalGastado;

    @FXML
    public Label lblUsuario;


    PizzaDAO pizzaDAO = new PizzaDAO();
    UsuarioDAO usuarioDAO = new UsuarioDAO();
    PedidoDAO pedidoDAO = new PedidoDAO();

    @FXML
    public void initialize() throws SQLException {

        lblUsuario.setText("Bienvenido, " + userName);

        pizzasPedidas.setText(pedidoDAO.getPizzasCompradas(userName));
      //  numPedidos.setText(pedidoDAO.getPedidosCliente(userName));
        //totalGastado.setText(pedidoDAO.getGastoEnPizzas(userName));
    }

}
