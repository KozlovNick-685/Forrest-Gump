module ru.itis.worms {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires jdk.compiler;


    opens ru.itis.worms to javafx.fxml;
    exports ru.itis.worms;
}