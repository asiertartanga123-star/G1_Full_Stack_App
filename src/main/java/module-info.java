module com.mycompany.tolotolopet {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;

    opens com.mycompany.tolotolopet to javafx.fxml;
    opens modelo to org.hibernate.orm.core;
    exports com.mycompany.tolotolopet;
}
