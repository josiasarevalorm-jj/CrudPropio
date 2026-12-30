module ec.edu.epn.librosfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens ec.edu.epn.librosfx to javafx.fxml;
    exports ec.edu.epn.librosfx;
}