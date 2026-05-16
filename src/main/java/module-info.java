module at.htlleonding.adressbook {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens at.htlleonding.adressbook to javafx.fxml;
    exports at.htlleonding.adressbook;
    exports at.htlleonding.adressbook.classes;
}