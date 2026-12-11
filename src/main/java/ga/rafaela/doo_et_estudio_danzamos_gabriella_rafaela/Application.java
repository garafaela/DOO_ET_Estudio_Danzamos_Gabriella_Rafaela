package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1005, 600);
        scene.getStylesheets().add(Application.class.getResource("estilos.css").toExternalForm());
        stage.setTitle("Estudio Danzamos");
        stage.setScene(scene);
        stage.show();
    }
}
