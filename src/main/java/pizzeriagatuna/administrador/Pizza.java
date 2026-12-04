package pizzeriagatuna.administrador;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Pizza {
    private String nombre;
    private double precio;
    private String descripcion;
    private String rutaProductoImagen;

}
