module _4ain.prenotazionecampi {
    requires javafx.controls;
    requires javafx.fxml;


    opens _4ain.prenotazionecampi to javafx.fxml;
    exports _4ain.prenotazionecampi;
    exports _4ain.prenotazionecampi.controller;
    opens _4ain.prenotazionecampi.controller to javafx.fxml;
}