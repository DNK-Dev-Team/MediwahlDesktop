module dev.dnkteam.mediwahldesktop {
    requires javafx.controls;
    requires javafx.fxml;


    opens dev.dnkteam.mediwahldesktop to javafx.fxml;
    exports dev.dnkteam.mediwahldesktop;
}