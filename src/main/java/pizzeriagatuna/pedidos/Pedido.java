package pizzeriagatuna.pedidos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    private int id;
    private int idCliente;
    private String estado;
    private int cantidad;
    private double total;

    public Pedido(int idCliente, String estado, int cantidad, double total) {
        this.idCliente = idCliente;
        this.estado = estado;
        this.cantidad = cantidad;
        this.total = total;
    }
}