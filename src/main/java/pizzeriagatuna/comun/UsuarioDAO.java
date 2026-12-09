package pizzeriagatuna.comun;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {


    public Usuario buscarPorUsuario(String nombreUsuario) throws SQLException {

        String sql = "SELECT id, nombre, usuario, email, contrasena, tipo, activo " +
                "FROM usuarios WHERE usuario = ?";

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
        String sql = "SELECT id, nombre, usuario, email, contrasena, tipo, activo " +
                "FROM usuarios WHERE email = ?";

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

    public boolean insertar(Usuario u) throws SQLException {
        String sql = "INSERT INTO usuario (nombre, usuario, email, contrasena, tipo, activo) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = ConexionDB.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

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

    public Usuario login(String usuarioOEmail, String contrasena) throws SQLException{
        String sql = "SELECT id, nombre, usuario, email, contrasena, tipo, activo " +
                "FROM usuarios WHERE (usuario = ? OR email = ?) AND contrasena = ? AND activo = TRUE";

        try(Connection connection = ConexionDB.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)){

            ps.setString(1, usuarioOEmail);
            ps.setString(2, usuarioOEmail);
            ps.setString(3, contrasena);

            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return mapearUsuario(rs);
                }
            }
        }
        return null;
    }


    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        return new Usuario(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("usuario"),
                rs.getString("email"),
                rs.getString("contrasena"),
                rs.getString("tipo"),
                rs.getBoolean("activo")
        );
    }
}
