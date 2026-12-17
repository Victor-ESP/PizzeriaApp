package pizzeriagatuna.administrador;


import pizzeriagatuna.comun.ConexionDB;

import java.sql.*;
import java.util.ArrayList;

public class PizzaDAO {


    public boolean subirPizza(Pizza pizza) throws SQLException {
        String sql = "INSERT INTO pizzas (nombre, descripcion, precio, stock, imagen, activa) " +
                "VALUES (?, ?, ?, 50, ?, true)";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, pizza.getNombre());
            ps.setString(2, pizza.getDescripcion());
            ps.setDouble(3, pizza.getPrecio());
            ps.setString(4, pizza.getRutaProductoImagen());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                return true;
            }

        }

        return false;
    }



    public ArrayList<Pizza> mostrar() throws SQLException{
        String sql = "SELECT nombre, precio, stock, imagen FROM pizzas";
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
                rs.getInt("stock"),
                rs.getString("imagen")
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

    public String getPizzasListadas() throws SQLException{
        String sql = "SELECT COUNT(id) FROM pizzas";


        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString(1);
                }
            }
        }
        return null;
    }

}
