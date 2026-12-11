package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.dao;

import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.conexion.ConexionBD;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.Curso;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.CursoAvanzado;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.CursoBasico;
import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.CursoIntermedio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAOMySQL implements CursoDAO {
    // ATRIBUTOS FINAL
    private static final String SELECT_ALL = "SELECT * FROM curso";
    private static final String INSERT_BASICO = "INSERT INTO curso(id_tipo,codigo_curso,nombre_curso,dia_curso,hora_inicio,cupos_totales,cupos_ocupados,estado,rut_profesor,requiere_antideslizantes,duracion_sesion) VALUES(1,?,?,?,?,?,?,?,?,?,?)";
    private static final String INSERT_INTERMEDIO = "INSERT INTO curso(id_tipo,codigo_curso,nombre_curso,dia_curso,hora_inicio,cupos_totales,cupos_ocupados,estado,rut_profesor,incluye_barra,requiere_zapatillas_punta) VALUES(2,?,?,?,?,?,?,?,?,?,?)";
    private static final String INSERT_AVANZADO = "INSERT INTO curso(id_tipo,codigo_curso,nombre_curso,dia_curso,hora_inicio,cupos_totales,cupos_ocupados,estado,rut_profesor,incluye_prep_obra,duracion_ciclo) VALUES(3,?,?,?,?,?,?,?,?,?,?)";
    private static final String UPDATE_BASICO = "UPDATE curso SET id_tipo = 1, codigo_curso = ?, nombre_curso = ?, dia_curso = ?, hora_inicio = ?, cupos_totales = ?, cupos_ocupados = ?, estado = ?, rut_profesor = ?, requiere_antideslizantes = ?, duracion_sesion = ? WHERE id = ?";
    private static final String UPDATE_INTERMEDIO = "UPDATE curso SET id_tipo = 2, codigo_curso = ?, nombre_curso = ?, dia_curso = ?, hora_inicio = ?, cupos_totales = ?, cupos_ocupados = ?, estado = ?, rut_profesor = ?,  incluye_barra = ?, requiere_zapatillas_punta = ? WHERE id = ?";
    private static final String UPDATE_AVANZADO = "UPDATE curso SET id_tipo = 3, codigo_curso = ?, nombre_curso = ?, dia_curso = ?, hora_inicio = ?, cupos_totales = ?, cupos_ocupados = ?, estado = ?, rut_profesor = ?, incluye_prep_obra = ?, duracion_ciclo = ? WHERE id = ?";
    private static final String DELETE = "DELETE FROM curso WHERE id = ?";


    // MÉTODOS CRUD INTERFAZ DAO
    @Override
    public List<Curso> obtenerTodos() throws PersistenciaException {
        List<Curso> todo = new ArrayList<>();

        try(
                Connection con = ConexionBD.getConnection();
                PreparedStatement ps = con.prepareStatement(SELECT_ALL);
                ResultSet rs = ps.executeQuery();
        )
        {
            while(rs.next()){
                todo.add(CursoMapper.mapear(rs));
            }

        }catch (SQLException | PersistenciaException e){
            throw new PersistenciaException("No se pudo obtener datos. ("+e.getMessage()+")",e);
        }
        return todo;
    }

    @Override
    public void insertar(Curso curso) throws PersistenciaException {
        String query = null;

        if (curso instanceof CursoBasico){
            query = INSERT_BASICO;
        } else if (curso instanceof CursoIntermedio){
            query = INSERT_INTERMEDIO;
        }else if (curso instanceof CursoAvanzado){
            query = INSERT_AVANZADO;
        }else{
            throw new PersistenciaException("Tipo de curso inválido.");
        }

        try(
                Connection con = ConexionBD.getConnection();
                PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
        )
        {
            ps.setString(1,curso.getCodigoCurso());
            ps.setString(2,curso.getNombreCurso());
            ps.setString(3,curso.getDiaCurso());
            ps.setString(4,curso.getHoraInicio());
            ps.setInt(5,curso.getCuposTotales());
            ps.setInt(6,curso.getCuposOcupados());
            ps.setString(7,curso.getEstado());
            ps.setString(8,curso.getProfesor().getRut());

            if (curso instanceof CursoBasico){
                ps.setBoolean(9, ((CursoBasico) curso).isRequiereAntideslizantes());
                ps.setInt(10,((CursoBasico) curso).getDuracionSesionMins());

            } else if (curso instanceof CursoIntermedio){
                ps.setBoolean(9, ((CursoIntermedio) curso).isIncluyeBarra());
                ps.setBoolean(10,((CursoIntermedio) curso).isRequiereZapatillasPunta());

            }else {
                ps.setBoolean(9, ((CursoAvanzado) curso).isIncluyePrepObra());
                ps.setInt(10,((CursoAvanzado) curso).getDuracionCicloSemanas());
            }

            ps.executeUpdate();

            try(ResultSet idNuevo = ps.getGeneratedKeys()){
                if (idNuevo.next()){
                    curso.setId(idNuevo.getInt(1));
                }
            }


        }catch (SQLException e){
            throw new PersistenciaException("No se pudo insertar. ("+e.getMessage()+")",e);
        }
    }

    @Override
    public void actualizar(Curso curso) throws PersistenciaException {
        String query = null;

        if (curso instanceof CursoBasico){
            query = UPDATE_BASICO;
        } else if (curso instanceof CursoIntermedio){
            query = UPDATE_INTERMEDIO;
        }else if (curso instanceof CursoAvanzado){
            query = UPDATE_AVANZADO;
        }else{
            throw new PersistenciaException("Tipo de curso inválido.");
        }

        try(
                Connection con = ConexionBD.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
        )
        {
            ps.setString(1,curso.getCodigoCurso());
            ps.setString(2,curso.getNombreCurso());
            ps.setString(3,curso.getDiaCurso());
            ps.setString(4,curso.getHoraInicio());
            ps.setInt(5,curso.getCuposTotales());
            ps.setInt(6,curso.getCuposOcupados());
            ps.setString(7,curso.getEstado());
            ps.setString(8,curso.getProfesor().getRut());


            if (curso instanceof CursoBasico){
                ps.setBoolean(9, ((CursoBasico) curso).isRequiereAntideslizantes());
                ps.setInt(10,((CursoBasico) curso).getDuracionSesionMins());

            } else if (curso instanceof CursoIntermedio){
                ps.setBoolean(9, ((CursoIntermedio) curso).isIncluyeBarra());
                ps.setBoolean(10,((CursoIntermedio) curso).isRequiereZapatillasPunta());

            }else {
                ps.setBoolean(9, ((CursoAvanzado) curso).isIncluyePrepObra());
                ps.setInt(10,((CursoAvanzado) curso).getDuracionCicloSemanas());
            }
            ps.setInt(11,curso.getId());
            ps.executeUpdate();

        }catch (SQLException e){
            throw new PersistenciaException("No se pudo actualizar. ("+e.getMessage()+")",e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        try(
                Connection con = ConexionBD.getConnection();
                PreparedStatement ps = con.prepareStatement(DELETE);
        )
        {
            ps.setInt(1,id);
            ps.executeUpdate();

        }catch (SQLException e){
            throw new PersistenciaException("No se pudo eliminar. ("+e.getMessage()+")",e);
        }
    }

    @Override
    public void eliminar(Curso curso) throws PersistenciaException {
        this.eliminar(curso.getId());
    }
}
