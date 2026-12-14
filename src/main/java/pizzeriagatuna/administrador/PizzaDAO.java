package pizzeriagatuna.administrador;


import pizzeriagatuna.comun.ConexionDB;
import pizzeriagatuna.comun.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PizzaDAO {

    public ArrayList<Pizza> mostrar() throws SQLException{
        String sql = "SELECT nombre, precio, stock FROM pizzas";
        ArrayList<Pizza> lista = new ArrayList<>();

        try(Connection connection = ConexionDB.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)) {

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPizza(rs));
                }
            }
        }
        return lista;
    }

    private Pizza mapearPizza(ResultSet rs) throws SQLException {
        return new Pizza(
                rs.getString("nombre"),
                rs.getDouble("precio"),
                rs.getInt("stock")
        );
    }

    public Pizza buscarPorNombre(String nombre) throws SQLException {
        String sql = "SELECT * FROM pizzas WHERE nombre = ?";


        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, nombre);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearPizza(rs);
                }
            }
        }
        return null;
    }
}
