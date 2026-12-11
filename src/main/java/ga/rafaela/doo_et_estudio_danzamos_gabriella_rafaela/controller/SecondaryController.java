package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.controller;

import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.dao.PersistenciaException;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.*;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.repository.Repository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.List;

public class SecondaryController {
    // ATRIBUTOS FXML
    @FXML private ComboBox<String> cmbTipoCurso;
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
    @FXML private Button btnBorrar;
    @FXML private Button btnCancelar;

    // ATRIBUTOS FINAL, REPO ES EL MISMO QUE MAINCONTROLLER
    private Repository repo;
    private boolean guardarExitoso;
    private Curso cursoEditable;
    private static final List<String> ESTADOS_ORDENADOS = List.of("Programado", "En Curso", "Finalizado", "Cancelado");

    // MÉTODOS FXML
    @FXML public void initialize(){
        iniciarComboBoxes();
        actualizarCamposHabilitados(this.cmbTipoCurso.getValue());
        this.cmbTipoCurso.valueProperty().addListener(((observable, oldValue, newValue) -> {
            actualizarCamposHabilitados(newValue);
        }));
    }


    @FXML void onGuardar(){
        String tipo = this.cmbTipoCurso.getValue();

        if (tipo == null){
            this.lblMensaje.setText("Debe seleccionar un tipo de curso primero.");
            return;
        }else{
            Curso curso = null;

            try{
                if (this.txtCodigo.getText() == null || this.txtNombre.getText() == null || this.cmbDia.getValue() == null || this.txtHoraInicio.getText() == null || this.cmbProfesor.getValue() == null || this.cmbEstado.getValue() == null || this.txtCuposTotales.getText() == null || this.txtCuposOcupados.getText() == null || this.txtCodigo.getText().isBlank() || this.txtNombre.getText().isBlank() || this.txtHoraInicio.getText().isBlank() || this.txtCuposTotales.getText().isBlank() || this.txtCuposOcupados.getText().isBlank()){
                    this.lblMensaje.setText("Debe rellenar todos los campos.");
                    return;

                }else {
                    String codigo = txtCodigo.getText().trim();
                    String nombre = txtNombre.getText().trim();
                    String dia = cmbDia.getValue().trim();
                    String hora = txtHoraInicio.getText().trim();
                    Profesor profe = cmbProfesor.getValue();
                    String estado = cmbEstado.getValue();
                    int cuposTotales;
                    int cuposOcupados;
                    try{
                        cuposTotales = Integer.parseInt(this.txtCuposTotales.getText().trim());
                        cuposOcupados = Integer.parseInt(this.txtCuposOcupados.getText().trim());
                    }catch (NumberFormatException e){
                        throw new IllegalArgumentException("Los cupos deben ser números positivos enteros. ("+e.getMessage()+")",e);
                    }

                    if (tipo.equals("Básico")){
                        if (this.cmbDuracionSesionMins.getValue() == null) {
                            this.lblMensaje.setText("Debe rellenar todos los campos.");
                            return;

                        } else {
                            Integer duracionSesion = this.cmbDuracionSesionMins.getValue();
                            boolean requiereAntideslizantes = this.chbRequiereAntideslizantes.isSelected();

                            curso = new CursoBasico(codigo, nombre, dia, hora, cuposTotales, cuposOcupados, estado, profe, requiereAntideslizantes, duracionSesion);
                        }
                    } else if (tipo.equals("Intermedio")) {
                        boolean incluyeBarra = this.chbIncluyeBarra.isSelected();
                        boolean requiereZapatillas = this.chbRequiereZapatillasPunta.isSelected();

                        curso = new CursoIntermedio(codigo,nombre,dia,hora,cuposTotales,cuposOcupados,estado,profe,incluyeBarra,requiereZapatillas);

                    } else if (tipo.equals("Avanzado")) {
                        if (this.cmbDuracionCicloSemanas.getValue() == null) {
                            this.lblMensaje.setText("Debe rellenar todos los campos.");
                            return;

                        } else {
                            Integer duracionCiclo = this.cmbDuracionCicloSemanas.getValue();
                            boolean incluyePrepObra = this.chbIncluyePrepObra.isSelected();

                            curso = new CursoAvanzado(codigo,nombre,dia,hora,cuposTotales,cuposOcupados,estado,profe,incluyePrepObra,duracionCiclo);
                        }
                    }
                }

            }catch (IllegalArgumentException e){
                this.lblMensaje.setText(e.getMessage());
                return;
            }

            try {
                if (curso != null){
                    if (this.cursoEditable != null) {
                        curso.setId(this.cursoEditable.getId());
                        this.repo.actualizar(curso);
                    } else {
                        this.repo.agregar(curso);

                    }
                    this.guardarExitoso = true;
                } else {
                    return;
                }
            } catch (PersistenciaException e){
                this.lblMensaje.setText("Error al guardar el curso. ("+e.getMessage()+")");
                return;
            }
        }

        Stage stage = (Stage) btnGuardar.getScene().getWindow();
        stage.close();
    }

    @FXML void onBorrar(){
        actualizarCamposHabilitados(null);
        limpiarCampos();
    }

    @FXML void onCancelar(){
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    // MÉTODOS AUXILIARES
    // RECIBE REPO DEL MAIN Y LO ASIGNA ACÁ
    public void setRepository(Repository repo){
        this.repo = repo;
    }

    // INICIALIZAR OPCIONES COMBOBOXES
    private void iniciarComboBoxes(){
        this.cmbTipoCurso.getItems().setAll("Básico","Intermedio","Avanzado");
        this.cmbDia.getItems().setAll("Miércoles","Jueves","Viernes","Sábado","Domingo");
        List<Profesor> profesores = new ProfesoresCatalogo().obtenerTodos();
        this.cmbProfesor.getItems().setAll(profesores);
        this.cmbEstado.getItems().setAll("Programado","En Curso","Finalizado","Cancelado");
        this.cmbDuracionSesionMins.getItems().setAll(60,120);
        this.cmbDuracionCicloSemanas.getItems().setAll(4,8,12);
    }

    // DEFINE CAMBOS HABILITADOS Y DESHABILITADOS DEPENDIENDO DEL TIPO DE CURSO
    private void actualizarCamposHabilitados(String tipo){
        if (cursoEditable != null){
            this.btnBorrar.setDisable(true);
        }
        if (tipo == null){
            this.cmbTipoCurso.setDisable(false);
            this.txtCodigo.setDisable(true);
            this.txtNombre.setDisable(true);
            this.cmbDia.setDisable(true);
            this.txtHoraInicio.setDisable(true);
            this.cmbProfesor.setDisable(true);
            this.cmbEstado.setDisable(true);
            this.txtCuposTotales.setDisable(true);
            this.txtCuposOcupados.setDisable(true);
            this.chbRequiereAntideslizantes.setDisable(true);
            this.cmbDuracionSesionMins.setDisable(true);
            this.chbIncluyeBarra.setDisable(true);
            this.chbRequiereZapatillasPunta.setDisable(true);
            this.chbIncluyePrepObra.setDisable(true);
            this.cmbDuracionCicloSemanas.setDisable(true);
            lblMensaje.setText("Debe elegir un tipo de curso.");

        } else {
            this.txtCodigo.setDisable(false);
            this.txtNombre.setDisable(false);
            this.cmbDia.setDisable(false);
            this.txtHoraInicio.setDisable(false);
            this.cmbProfesor.setDisable(false);
            this.cmbEstado.setDisable(false);
            this.txtCuposTotales.setDisable(false);
            this.txtCuposOcupados.setDisable(false);
            this.lblMensaje.setText("");

            if (tipo.equals("Básico")) {
                this.chbRequiereAntideslizantes.setDisable(false);
                this.cmbDuracionSesionMins.setDisable(false);
                this.chbIncluyeBarra.setDisable(true);
                this.chbRequiereZapatillasPunta.setDisable(true);
                this.chbIncluyePrepObra.setDisable(true);
                this.cmbDuracionCicloSemanas.setDisable(true);

            } else if (tipo.equals("Intermedio")) {
                this.chbRequiereAntideslizantes.setDisable(true);
                this.cmbDuracionSesionMins.setDisable(true);
                this.chbIncluyeBarra.setDisable(false);
                this.chbRequiereZapatillasPunta.setDisable(false);
                this.chbIncluyePrepObra.setDisable(true);
                this.cmbDuracionCicloSemanas.setDisable(true);


            } else if (tipo.equals("Avanzado")){
                this.chbRequiereAntideslizantes.setDisable(true);
                this.cmbDuracionSesionMins.setDisable(true);
                this.chbIncluyeBarra.setDisable(true);
                this.chbRequiereZapatillasPunta.setDisable(true);
                this.chbIncluyePrepObra.setDisable(false);
                this.cmbDuracionCicloSemanas.setDisable(false);
            }
        }
    }

    // LIMPIA CAMPOS CUANDO PINCHO CANCELAR
    private void limpiarCampos(){

        this.cmbTipoCurso.getSelectionModel().clearSelection();
        this.txtCodigo.clear();
        this.txtNombre.clear();
        this.cmbDia.getSelectionModel().clearSelection();
        this.txtHoraInicio.clear();
        this.cmbProfesor.getSelectionModel().clearSelection();
        this.cmbEstado.getSelectionModel().clearSelection();
        this.txtCuposTotales.clear();
        this.txtCuposOcupados.clear();
        this.chbRequiereAntideslizantes.setSelected(false);
        this.cmbDuracionSesionMins.getSelectionModel().clearSelection();
        this.chbIncluyeBarra.setSelected(false);
        this.chbRequiereZapatillasPunta.setSelected(false);
        this.chbIncluyePrepObra.setSelected(false);
        this.cmbDuracionCicloSemanas.getSelectionModel().clearSelection();

    }

    // SIEMPRE QUE SE INICIA EL CONTROLLER ES FALSO, SOLO SE PONE TRUE CUANDO SE GUARDA UN CURSO CORRECTAMENTE
    public boolean isGuardarExitoso(){
        return this.guardarExitoso;
    }

    // CARGA DATOS DEL CURSO SELECCIONADO PARA EDITAR
    public void cargarCursoEditable(Curso curso){
        if(curso == null){
            return;
        }

        this.cursoEditable = curso;
        this.cmbTipoCurso.setValue(curso.obtenerTipoCurso());
        actualizarCamposHabilitados(this.cmbTipoCurso.getValue());
        this.cmbTipoCurso.setDisable(true);

        this.txtCodigo.setText(curso.getCodigoCurso());
        this.txtNombre.setText(curso.getNombreCurso());
        this.cmbDia.setValue(curso.getDiaCurso());
        this.txtHoraInicio.setText(curso.getHoraInicio());
        this.cmbProfesor.setValue(curso.getProfesor());
        this.setEstadosPermitidos(curso.getEstado());
        this.cmbEstado.setValue(curso.getEstado());
        this.txtCuposTotales.setText(Integer.toString(curso.getCuposTotales()));
        this.txtCuposOcupados.setText(Integer.toString(curso.getCuposOcupados()));

        if (curso instanceof CursoBasico){
            this.chbRequiereAntideslizantes.setSelected(((CursoBasico) curso).isRequiereAntideslizantes());
            this.cmbDuracionSesionMins.setValue(((CursoBasico) curso).getDuracionSesionMins());

        } else if (curso instanceof CursoIntermedio) {
            this.chbIncluyeBarra.setSelected(((CursoIntermedio) curso).isIncluyeBarra());
            this.chbRequiereZapatillasPunta.setSelected(((CursoIntermedio) curso).isRequiereZapatillasPunta());

        } else if (curso instanceof CursoAvanzado) {
            this.chbIncluyePrepObra.setSelected(((CursoAvanzado) curso).isIncluyePrepObra());
            this.cmbDuracionCicloSemanas.setValue(((CursoAvanzado) curso).getDuracionCicloSemanas());
        }
    }

    // REQUERIMIENTO R1: ESTADOS EN ORDEN DEFINIDO > DEPENDIENDO DEL ESTADO, AL EDITAR SE DESHABILITAN LOS ESTADOS PERMITIDOS
    private void setEstadosPermitidos(String estado){
        if (estado.equals("Finalizado") || estado.equals("Cancelado")){
            this.cmbEstado.setDisable(true);
        } else{
            int index = ESTADOS_ORDENADOS.indexOf(estado);

            if (index == -1){
                return;
            }

            List<String> estadosPermitidos = ESTADOS_ORDENADOS.subList(index, ESTADOS_ORDENADOS.size());
            this.cmbEstado.getItems().setAll(estadosPermitidos);
        }
    }
}
