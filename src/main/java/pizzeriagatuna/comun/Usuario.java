package pizzeriagatuna.comun;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    private int id;
    private String nombre;
    private String usuario;
    private String email;
    private String contrasena;
    private String tipo;
    private boolean activo;

    public Usuario(String nombre, String usuario, String email,
                   String contrasena, String tipo, boolean activo) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.email = email;
        this.contrasena = contrasena;
        this.tipo = tipo;
        this.activo = activo;
    }

}
