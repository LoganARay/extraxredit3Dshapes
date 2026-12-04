module org.example.extraxredit3dshapes {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.fxyz3d.importers;



    opens org.example.extraxredit3dshapes to javafx.fxml;
    exports org.example.extraxredit3dshapes;
}