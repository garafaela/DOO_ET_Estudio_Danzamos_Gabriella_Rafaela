package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.dao;

import ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model.*;

import java.sql.ResultSet;
import java.sql.SQLException;

// CLASE FINAL PORQUE NO PERMITE CREAR SUBCLASES
public final class CursoMapper {

    // STATIC PORQUE PERTENECE A LA CLASE Y NO SU OBJETO, NO ES NECESARIO INSTANCIAR OBJETO, POR ESO SIN CONSTRUCTOR
    public static Curso mapear(ResultSet rsQuery) throws SQLException, PersistenciaException{
        Curso curso = null;

        int id = rsQuery.getInt("id");
        int tipo = rsQuery.getInt("id_tipo");
        String codigo = rsQuery.getString("codigo_curso");
        String nombre = rsQuery.getString("nombre_curso");
        String dia = rsQuery.getString("dia_curso");
        String horaInicio = rsQuery.getString("hora_inicio");
        int cuposTotal = rsQuery.getInt("cupos_totales");
        int cuposOcupados = rsQuery.getInt("cupos_ocupados");
        String estado = rsQuery.getString("estado");
        String rutProfesor = rsQuery.getString("rut_profesor");
        Profesor profesor;

        try{
            profesor = new ProfesoresCatalogo().buscarRut(rutProfesor);
        }catch (IllegalArgumentException e){
            throw new PersistenciaException("No se encontró el profesor asociado al RUT.("+e.getMessage()+")",e);
        }

        if(tipo == 1){
            // Básico
            boolean requiereAntideslizantes = rsQuery.getBoolean("requiere_antideslizantes");
            int duracionSesion = rsQuery.getInt("duracion_sesion");
            curso = new CursoBasico(codigo,nombre,dia,horaInicio,cuposTotal,cuposOcupados,estado,profesor,requiereAntideslizantes,duracionSesion);

        } else if (tipo == 2) {
            // Intermedio
            boolean incluyeBarra = rsQuery.getBoolean("incluye_barra");
            boolean requiereZapatillasPunta = rsQuery.getBoolean("requiere_zapatillas_punta");
            curso = new CursoIntermedio(codigo,nombre,dia,horaInicio,cuposTotal,cuposOcupados,estado,profesor,incluyeBarra,requiereZapatillasPunta);

        } else if (tipo == 3) {
            // Avanzado
            boolean incluyePrepObra = rsQuery.getBoolean("incluye_prep_obra");
            int duracionCiclo = rsQuery.getInt("duracion_ciclo");
            curso = new CursoAvanzado(codigo,nombre,dia,horaInicio,cuposTotal,cuposOcupados,estado,profesor,incluyePrepObra,duracionCiclo);

        }else{
            throw new PersistenciaException("Tipo de curso inválido.");
        }

        curso.setId(id);
        return curso;
    }
}