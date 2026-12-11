package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.repository;

import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.dao.PersistenciaException;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.Curso;

import java.util.List;

public interface Repository{
    // CARGA CURSOS LOCALMENTE USANDO EL DAO
    void cargar() throws PersistenciaException;

    // GENERA LISTA DE CURSOS YA CARGADOS
    List<Curso> listar();

    // AGREGAR CURSO A LISTA LOCAL
    void agregar(Curso curso) throws PersistenciaException;

    // ELIMINAR CURSO DE LISTA LOCAL
    void eliminar(Curso curso) throws PersistenciaException;

    // ACTUALIZAR CURSO EXISTENTE
    void actualizar(Curso curso) throws PersistenciaException;
}