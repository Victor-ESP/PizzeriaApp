package pizzeriagatuna.comun;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class UsuarioDAO {

    public Usuario buscarPorUsuario(String nombreUsuario) throws SQLException {

        String sql = "SELECT * FROM usuarios WHERE usuario = ?";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, nombreUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
        }

        return null;
    }

    public Usuario buscarPorEmail(String email) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE email = ?";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
        }
        return null;
    }

    public static boolean modificar(Usuario u, Usuario usuario2) throws SQLException {
        String sql = "UPDATE usuarios SET nombre = ?, usuario = ?, email = ?, password = ? WHERE id = ?";


        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getUsuario());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getContrasena());
            ps.setInt(5, usuario2.getId());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                return true;
            }

        }

        return false;
    }

    public static boolean insertar(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuarios (nombre, usuario, email, password, tipo, activo) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getUsuario());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getContrasena());
            ps.setString(5, u.getTipo());
            ps.setBoolean(6, u.isActivo());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        u.setId(keys.getInt(1));
                    }
                }
                return true;
            }

        }

        return false;
    }

    public Usuario login(String usuarioOEmail, String contrasena) throws SQLException {
        String sql = "SELECT id, nombre, usuario, email, password, tipo, activo " +
                "FROM usuarios WHERE (usuario = ? OR email = ?) AND password = ? AND activo = TRUE";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, usuarioOEmail);
            ps.setString(2, usuarioOEmail);
            ps.setString(3, contrasena);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }
            }
        }
        return null;
    }

    public List<Usuario> listarTodos() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, usuario, email, password, tipo, activo FROM usuarios";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearUsuario(rs));
            }
        }

        return lista;
    }

    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("usuario"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("tipo"),
                rs.getBoolean("activo")
        );
    }

    public String getTotalClientes() throws SQLException {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT COUNT(id) FROM usuarios WHERE tipo != 'Propietario'";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getString(1);
            }

        }
        return null;
    }
}
