package pizzeriagatuna.administrador;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Pizza {
    private String nombre;
    private double precio;
    private int stock;
    private String descripcion;
    private String rutaProductoImagen;

    public Pizza(String nombre, double precio, int stock, String imagen) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.rutaProductoImagen = imagen;
    }

}
