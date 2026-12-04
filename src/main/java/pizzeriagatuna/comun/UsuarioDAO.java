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
