package pizzeriagatuna.cliente;

import pizzeriagatuna.comun.ConexionDB;

public class ClientesInicio {

        public static void main(String[] args) {
            try (var conn = ConexionDB.getConnection()) {
                System.out.println("Conectado a bella_pizza correctamente.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

}
