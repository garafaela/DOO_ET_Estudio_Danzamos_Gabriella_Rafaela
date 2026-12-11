package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.dao;

import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.Curso;

import java.util.List;

public interface CursoDAO {

    // OBTIENE TODOS LOS CURSOS Y RETORNA UNA LISTA
    List<Curso> obtenerTodos() throws PersistenciaException;

    // INSERTA UN CURSO NUEVO A BD
    void insertar(Curso curso) throws PersistenciaException;

    // ACTUALIZA CURSO EXISTENTE EN BD
    void actualizar(Curso curso) throws PersistenciaException;

    // ELIMINA CURSO EXISTENTE EN BD POR SU ID
    void eliminar(int id) throws PersistenciaException;

    // ELIMINA CURSO EXISTENTE EN BD (AUXILIAR)
    void eliminar(Curso curso) throws PersistenciaException;
}
