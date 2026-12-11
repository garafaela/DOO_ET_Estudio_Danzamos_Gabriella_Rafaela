package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.controller;

import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.Curso;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MainController {
    @FXML private TextField txtBuscarCodigo;
    @FXML private Label lblTotalCursos;
    @FXML private Label lblProgramados;
    @FXML private Label lblEnCurso;
    @FXML private Label lblFinalizados;
    @FXML private Label lblCancelados;
    @FXML private TableView<Curso> tablaCursos;
    @FXML private TableColumn<Curso, String> colCodigo;
    @FXML private TableColumn<Curso, String> colTipoCurso;
    @FXML private TableColumn<Curso, String> colNombreCurso;
    @FXML private TableColumn<Curso, String> colDiaCurso;
    @FXML private TableColumn<Curso, String> colHoraInicio;
    @FXML private TableColumn<Curso, String> colProfesor;
    @FXML private TableColumn<Curso, String> colEstado;
    @FXML private TableColumn<Curso, String> colValorMensualidad;
    @FXML private TableColumn<Curso, String> colValorClaseSuelta;
    @FXML private TableColumn<Curso, String> colCuposDisponibles;
    @FXML private Label lblTotalRecaudado;
    @FXML private Label lblMensaje;
    @FXML private Button btnRegistrarCurso;
    @FXML private Button btnEditarCurso;
    @FXML private Button btnEliminarCurso;

    @FXML
    private void onRegistrarCurso(){

    }

    @FXML
    private void onEditarCurso(){

    }

    @FXML
    private void onEliminarCurso(){

    }

}
