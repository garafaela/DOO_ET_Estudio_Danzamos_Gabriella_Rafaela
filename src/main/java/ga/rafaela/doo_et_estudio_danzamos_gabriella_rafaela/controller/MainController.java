package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.controller;

import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.Application;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.dao.CursoDAOMySQL;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.dao.PersistenciaException;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.ClaseSueltaImpartible;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.Curso;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.repository.CursoRepository;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.repository.Repository;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {
    // ATRIBUTOS FXML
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

    // ATRIBUTOS FINAL, REPO QUE REQUIERE DAO, LISTA OBSERVABLE + LISTA FILTRADA PARA PODER BUSCAR/FILTRAR
    private final Repository repo = new CursoRepository(new CursoDAOMySQL());
    private final ObservableList<Curso> cursos = FXCollections.observableArrayList();
    private final FilteredList<Curso> cursosFiltered = new FilteredList<>(cursos);

    // MÉTODOS FXML
    @FXML private void initialize(){
        iniciarTabla();

        try{
            this.repo.cargar();
            actualizarListaObservable();
        } catch (PersistenciaException e) {
            lblMensaje.setText("No se pudieron cargar los cursos. ("+e.getMessage()+")");
        }
    }

    @FXML private void onRegistrarCurso(){
        try{
            FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("secondary-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 700, 500);
            scene.getStylesheets().add(Application.class.getResource("estilos.css").toExternalForm());
            SecondaryController secondaryController = fxmlLoader.getController();
            secondaryController.setRepository(repo);

            Stage stage = new Stage();
            stage.setTitle("Registrar Cursos");
            stage.setScene(scene);
            stage.showAndWait();

            if(secondaryController.isGuardarExitoso()){
                actualizarListaObservable();
                this.lblMensaje.setText("¡Curso registrado exitosamente!");
            }
        } catch (IOException e) {
            lblMensaje.setText("No se pudo abrir el editor. ("+e.getMessage()+")");
        }
    }

    @FXML private void onEditarCurso(){
        if(tablaCursos.getSelectionModel().getSelectedItem() == null){
            lblMensaje.setText("Debe seleccionar un curso para editar.");
            return;
        }
        try{
            Curso seleccion = tablaCursos.getSelectionModel().getSelectedItem();

            FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("secondary-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 700, 500);
            scene.getStylesheets().add(Application.class.getResource("estilos.css").toExternalForm());
            SecondaryController secondaryController = fxmlLoader.getController();
            secondaryController.setRepository(repo);
            secondaryController.cargarCursoEditable(seleccion);

            Stage stage = new Stage();
            stage.setTitle("Editor de Cursos");
            stage.setScene(scene);
            stage.showAndWait();

            if(secondaryController.isGuardarExitoso()){
                actualizarListaObservable();
                this.lblMensaje.setText("¡Curso actualizado exitosamente!");
            }
        } catch (IOException e) {
            lblMensaje.setText("No se pudo abrir el editor. ("+e.getMessage()+")");
        }
    }

    @FXML private void onEliminarCurso(){
        if(tablaCursos.getSelectionModel().getSelectedItem() == null){
            lblMensaje.setText("Debe seleccionar un curso para eliminar.");
            return;
        }

        try{
            Curso seleccion = tablaCursos.getSelectionModel().getSelectedItem();
            this.repo.eliminar(seleccion);
            actualizarListaObservable();
            lblMensaje.setText("¡Curso eliminado exitosamente!");
        }catch (PersistenciaException e){
            lblMensaje.setText("Error al eliminar el curso. ("+e.getMessage()+")");
        }
    }

    // MÉTODOS AUXILIARES
    // INICIALIZA TABLA CON INFO DE CURSOS + BÚSQUEDA POR CÓDIGO O PROFESOR
    private void iniciarTabla(){
        SortedList<Curso> cursosSorted = new SortedList<>(cursosFiltered);
        cursosSorted.comparatorProperty().bind(this.tablaCursos.comparatorProperty());
        this.tablaCursos.setItems(cursosSorted);

        this.colCodigo.setCellValueFactory(celda-> new ReadOnlyStringWrapper(celda.getValue().getCodigoCurso()));
        this.colTipoCurso.setCellValueFactory(celda -> new ReadOnlyStringWrapper(celda.getValue().obtenerTipoCurso()));
        this.colNombreCurso.setCellValueFactory(celda -> new ReadOnlyStringWrapper(celda.getValue().getNombreCurso()));
        this.colDiaCurso.setCellValueFactory(celda -> new ReadOnlyStringWrapper(celda.getValue().getDiaCurso()));
        this.colHoraInicio.setCellValueFactory(celda -> new ReadOnlyStringWrapper(celda.getValue().getHoraInicio()));
        this.colProfesor.setCellValueFactory(celda -> new ReadOnlyStringWrapper(celda.getValue().obtenerNombreProfesor()));
        this.colEstado.setCellValueFactory(celda -> new ReadOnlyStringWrapper(celda.getValue().getEstado()));
        this.colValorMensualidad.setCellValueFactory(celda -> new ReadOnlyStringWrapper(celda.getValue().obtenerMensualidadTexto()));
        this.colValorClaseSuelta.setCellValueFactory(celda ->
        {
            Curso curso = celda.getValue();
            if(curso instanceof ClaseSueltaImpartible){
                return new ReadOnlyStringWrapper(((ClaseSueltaImpartible) curso).obtenerValorClaseSueltaTexto());
            }
            return new ReadOnlyStringWrapper("-");
        });
        this.colCuposDisponibles.setCellValueFactory(celda -> new ReadOnlyStringWrapper(Integer.toString(celda.getValue().getCuposTotales()-celda.getValue().getCuposOcupados())));

        this.txtBuscarCodigo.textProperty().addListener((observable, oldValue, newValue) -> {
            cursosFiltered.setPredicate(curso -> newValue == null || newValue.isEmpty() || curso.getCodigoCurso().toLowerCase().contains(newValue.toLowerCase()) || curso.getProfesor().getNombre().toLowerCase().contains(newValue.toLowerCase()));
        });
    }

    // ACTUALIZA LISTA OBSERVABLE CON LA LISTA DEL REPO (OBTENIDA CON EL DAO)
    private void actualizarListaObservable(){
        this.cursos.setAll(repo.listar());
        actualizarContadores();
    }

    // I4: INDICADORES PERMANENTES > ACTUALIZA CONTADORES PERMANENTES DE CURSOS Y SUMA TOTAL RECAUDADO DE ACUERDO A CUPOS OCUPADOS*PAGO MENSUALIDAD
    private void actualizarContadores(){
        int totalCursos = this.cursos.size();
        int programados = 0;
        int enCurso = 0;
        int finalizados = 0;
        int cancelados = 0;
        int totalRecaudado = 0;

        for(Curso c : cursos){
            if (c.getEstado().equals("Programado")){
                programados += 1;

            } else if (c.getEstado().equals("En Curso")) {
                enCurso += 1;

            } else if (c.getEstado().equals("Finalizado")) {
                finalizados += 1;

            } else if (c.getEstado().equals("Cancelado")){
                cancelados += 1;
            }

            if (!c.getEstado().equals("Cancelado")){
                totalRecaudado += c.getCuposOcupados()*c.calcularMensualidad();
            }
        }
        this.lblTotalCursos.setText(Integer.toString(totalCursos));
        this.lblProgramados.setText(Integer.toString(programados));
        this.lblEnCurso.setText(Integer.toString(enCurso));
        this.lblFinalizados.setText(Integer.toString(finalizados));
        this.lblCancelados.setText(Integer.toString(cancelados));
        this.lblTotalRecaudado.setText("$"+totalRecaudado);
    }
}
