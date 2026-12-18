module com.mycompany.tolotolopet {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;

    opens com.mycompany.tolotolopet to javafx.fxml;
    opens modelo;
    exports com.mycompany.tolotolopet;
}