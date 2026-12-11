package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.repository;

import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.dao.CursoDAO;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.dao.PersistenciaException;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.Curso;

import java.util.ArrayList;
import java.util.List;

public class CursoRepository implements Repository {

    // ATRIBUTOS FINAL
    private final CursoDAO cursoDAO;
    private final List<Curso> todosCursos = new ArrayList<>();

    // CONSTRUCTOR RECIBE DAO COMO PARÁMETRO
    public CursoRepository(CursoDAO cursoDao){
        this.cursoDAO = cursoDao;
    }

    // MÉTODOS CRUD INTERFAZ REPO
    @Override
    public void cargar() throws PersistenciaException {
        this.todosCursos.clear();
        this.todosCursos.addAll(this.cursoDAO.obtenerTodos());
    }

    @Override
    public List<Curso> listar() {
        List<Curso> copiaTodo = new ArrayList<>(this.todosCursos);
        return copiaTodo;
    }

    @Override
    public void agregar(Curso curso) throws PersistenciaException {
        this.cursoDAO.insertar(curso);
        this.todosCursos.add(curso);
    }

    @Override
    public void eliminar(Curso curso) throws PersistenciaException {
        this.cursoDAO.eliminar(curso);
        this.todosCursos.remove(curso);
    }

    @Override
    public void actualizar(Curso curso) throws PersistenciaException{
        this.cursoDAO.actualizar(curso);
        this.cargar();
    }
}
