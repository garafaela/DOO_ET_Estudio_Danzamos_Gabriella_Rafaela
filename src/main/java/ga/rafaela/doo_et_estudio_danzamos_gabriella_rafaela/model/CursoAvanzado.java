package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model;

public class CursoAvanzado extends Curso{
    // ATRIBUTOS
    private boolean incluyePrepObra;
    private int duracionCicloSemanas;

    // CONSTRUCTOR
    public CursoAvanzado(String codigoCurso, String nombreCurso, String diaCurso, String horaInicio, int cuposTotales, Profesor profesor, boolean incluyePrepObra, int duracionCicloSemanas){
        super(codigoCurso, nombreCurso, diaCurso, horaInicio, cuposTotales,profesor);
        this.incluyePrepObra = incluyePrepObra;
        setDuracionCicloSemanas(duracionCicloSemanas);
    }

    public CursoAvanzado(String codigoCurso, String nombreCurso, String diaCurso, String horaInicio, int cuposTotales, int cuposOcupados, String estado, Profesor profesor, boolean incluyePrepObra, int duracionCicloSemanas){
        super(codigoCurso, nombreCurso, diaCurso, horaInicio, cuposTotales, cuposOcupados, estado, profesor);
        this.incluyePrepObra = incluyePrepObra;
        setDuracionCicloSemanas(duracionCicloSemanas);
    }

    // GETTERS Y SETTERS
    public boolean isIncluyePrepObra() {
        return incluyePrepObra;
    }
    public void setIncluyePrepObra(boolean incluyePrepObra) {
        this.incluyePrepObra = incluyePrepObra;
    }
    public int getDuracionCicloSemanas() {
        return duracionCicloSemanas;
    }
    public void setDuracionCicloSemanas(int duracionCicloSemanas) {
        if (duracionCicloSemanas != 4 && duracionCicloSemanas != 8 && duracionCicloSemanas != 12) {
            throw new IllegalArgumentException("Los ciclos del curso avanzado duran 4, 8 o 12 semanas.");
        }else {
            this.duracionCicloSemanas = duracionCicloSemanas;
        }
    }

    // MÉTODOS HEREDADOS (CURSO AVANZADO NO IMPARTE CLASE SUELTA, NO IMPLEMENTA INTERFAZ)
    public int calcularMensualidad(){
        int mensualidadBase = 36000;
        if(this.incluyePrepObra){
            return mensualidadBase + 14000;
        } else {
            return mensualidadBase;
        }
    }

    public String obtenerTipoCurso(){
        return "Avanzado";
    }
}

