module com.unahpoom.factura {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens com.unahpoom.factura to javafx.fxml;
    exports com.unahpoom.factura;
}
