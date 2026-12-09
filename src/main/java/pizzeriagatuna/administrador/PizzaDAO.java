package pizzeriagatuna.administrador;


import pizzeriagatuna.comun.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

public class PizzaDAO {

    public ArrayList<Pizza> mostrar() {
        String sql = "SELECT * FROM pizzas WHERE nombre = ?";

        try(Connection connection = ConexionDB.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)){

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
