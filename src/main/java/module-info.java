module ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;

    opens ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela to javafx.fxml;
    exports ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela;
    exports ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.controller;
    opens ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.controller to javafx.fxml;
}