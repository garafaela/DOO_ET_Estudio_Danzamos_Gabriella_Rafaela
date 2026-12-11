package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.controller;

import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.Profesor;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class SecondaryController {
    @FXML
    private ComboBox<String> cmbTipoCurso;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cmbDia;
    @FXML private TextField txtHoraInicio;
    @FXML private ComboBox<Profesor> cmbProfesor;
    @FXML private ComboBox<String> cmbEstado;
    @FXML private TextField txtCuposTotales;
    @FXML private TextField txtCuposOcupados;

    @FXML private CheckBox chbRequiereAntideslizantes;
    @FXML private ComboBox<Integer> cmbDuracionSesionMins;
    @FXML private CheckBox chbIncluyeBarra;
    @FXML private CheckBox chbRequiereZapatillasPunta;
    @FXML private CheckBox chbIncluyePrepObra;
    @FXML private ComboBox<Integer> cmbDuracionCicloSemanas;
    @FXML private Label lblMensaje;
    @FXML private Button btnGuardar;
    @FXML private Button btnCancelar;


    @FXML
    private void onGuardar(){

    }

    @FXML
    private void onCancelar(){

    }
}
