module org.example.backery_management_system_layerd {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.backery_management_system_layerd to javafx.fxml;
    exports org.example.backery_management_system_layerd;
}