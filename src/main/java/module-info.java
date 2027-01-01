module com.mycompany.tolotolopet {
    requires javafx.controls;
    requires javafx.fxml;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;
    requires java.naming;   
    requires java.sql;
    requires java.base;

    opens com.mycompany.tolotolopet to javafx.fxml;
    opens controladores to javafx.fxml;
    opens modelo to org.hibernate.orm.core;

    exports com.mycompany.tolotolopet;
    exports controladores;
    exports modelo;
}