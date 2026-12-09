module com.example.pizzeriagatuna {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome5;
    requires static lombok;
    requires java.sql;
    requires mysql.connector.j;


    opens pizzeriagatuna to javafx.fxml;
    exports pizzeriagatuna;
    exports pizzeriagatuna.administrador;
    opens pizzeriagatuna.administrador to javafx.fxml;
    exports pizzeriagatuna.cliente;
    opens pizzeriagatuna.cliente to javafx.fxml;
    exports pizzeriagatuna.comun;
    opens pizzeriagatuna.comun to javafx.fxml;
}