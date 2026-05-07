module org.example.desktop_cozinha {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.desktop_cozinha to javafx.fxml;
    exports org.example.desktop_cozinha;
}