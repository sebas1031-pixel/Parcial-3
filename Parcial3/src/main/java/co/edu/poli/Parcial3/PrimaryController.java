package co.edu.poli.Parcial3;

import java.io.IOException;
import javafx.fxml.FXML;

public class PrimaryController {

    @FXML
    private void openProducciones() throws IOException {
        App.setRoot("crud_produccion");
    }

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
}
