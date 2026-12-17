package pizzeriagatuna.pedidos;

import pizzeriagatuna.comun.ConexionDB;
import pizzeriagatuna.comun.Usuario;
import pizzeriagatuna.comun.UsuarioDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    public boolean insertar(Pedido pedido) throws SQLException {
        String sql = "INSERT INTO pedidos (id_cliente, estado, cantidad) VALUES (?, ?, ?)";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, pedido.getIdCliente());
            ps.setString(2, pedido.getEstado());
            ps.setInt(3, pedido.getCantidad());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        pedido.setId(keys.getInt(1));
                    }
                }
                return true;
            }
        }
        return false;
    }

    public List<Pedido> listarTodos() throws SQLException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT id, id_cliente, estado, cantidad FROM pedidos ORDER BY id DESC";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearPedido(rs));
            }
        }
        return lista;
    }

    public List<Pedido> listarPorCliente(int idCliente) throws SQLException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT id, id_cliente, estado, cantidad FROM pedidos WHERE id_cliente = ? ORDER BY id DESC";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPedido(rs));
                }
            }
        }
        return lista;
    }

    public boolean actualizarEstado(int idPedido, String nuevoEstado) throws SQLException {
        String sql = "UPDATE pedidos SET estado = ? WHERE id = ?";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setInt(2, idPedido);

            return ps.executeUpdate() > 0;
        }
    }

    private Pedido mapearPedido(ResultSet rs) throws SQLException {
        return new Pedido(
                rs.getInt("id"),
                rs.getInt("id_cliente"),
                rs.getString("estado"),
                rs.getInt("cantidad"),
                rs.getDouble("total")
        );
    }

    public String getPizzasVendidas() throws SQLException{
        String sql = "SELECT COUNT(id) FROM pedidos";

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

    public String getDineroGanado() throws SQLException {
        String sql = "SELECT COALESCE(SUM(total), 0) FROM pedidos";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getString(1);
            }
        }

        return "0";
    }

    public String getPizzasCompradas(String userName) throws SQLException {

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        String sql = "SELECT SUM(cantidad) FROM pedidos WHERE id_cliente = ?";

        //he tenido que crear un usuario
        Usuario usuario = new Usuario();
        // recoger sus datos
        usuario = usuarioDAO.buscarPorUsuario(userName);
        // darle solo lo que me interesa para otra query
        int idCliente = usuario.getId();

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ps.setInt(1, idCliente);

            if (rs.next()) {
                return rs.getString(1);
            }
        }

        return "0";
    }
}