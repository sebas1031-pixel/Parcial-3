module co.edu.poli.Parcial3 {
    requires javafx.controls;
    requires javafx.fxml;

    exports co.edu.poli.Parcial3;
    opens   co.edu.poli.Parcial3 to javafx.fxml;
}
