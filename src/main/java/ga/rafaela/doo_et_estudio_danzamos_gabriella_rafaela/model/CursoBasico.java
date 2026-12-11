package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model;

public class CursoBasico extends Curso implements ClaseSueltaImpartible{
    // ATRIBUTOS
    private boolean requiereAntideslizantes;
    private int duracionSesionMins;

    // CONSTRUCTOR 1
    public CursoBasico(String codigoCurso, String nombreCurso, String diaCurso, String horaInicio, int cuposTotales, Profesor profesor, boolean requiereAntideslizantes, int duracionSesionMins){
        super(codigoCurso, nombreCurso, diaCurso, horaInicio, cuposTotales, profesor);
        this.requiereAntideslizantes = requiereAntideslizantes;
        setDuracionSesionMins(duracionSesionMins);
    }

    // CONSTRUCTOR 2
    public CursoBasico(String codigoCurso, String nombreCurso, String diaCurso, String horaInicio, int cuposTotales, int cuposOcupados, String estado, Profesor profesor, boolean requiereAntideslizantes, int duracionSesionMins){
        super(codigoCurso, nombreCurso, diaCurso, horaInicio, cuposTotales, cuposOcupados, estado, profesor);
        this.requiereAntideslizantes = requiereAntideslizantes;
        setDuracionSesionMins(duracionSesionMins);
    }

    // GETTERS Y SETTERS
    public boolean isRequiereAntideslizantes() {
        return requiereAntideslizantes;
    }
    public void setRequiereAntideslizantes(boolean requiereAntideslizantes) {
        this.requiereAntideslizantes = requiereAntideslizantes;
    }
    public int getDuracionSesionMins() {
        return duracionSesionMins;
    }
    public void setDuracionSesionMins(int duracionSesionMins) {
        if(duracionSesionMins!= 60 && duracionSesionMins != 120){
            throw new IllegalArgumentException("Las sesiones tienen una duración de 60 o 120 mins.");
        }else{
            this.duracionSesionMins = duracionSesionMins;
        }
    }


    // MÉTODOS HEREDADOS
    public int calcularMensualidad(){
        int mensualidadBase = 30000;
        if (this.duracionSesionMins == 120){
            return mensualidadBase + 26000;
        }else{
            return mensualidadBase;
        }
    }

    public String obtenerTipoCurso(){
        return "Básico";
    }

    // MÉTODOS INTERFAZ
    @Override
    public int calcularValorClaseSuelta(){
        int valorBase = 8000;
        if (this.duracionSesionMins == 120){
            return valorBase + 7000;
        }else{
            return valorBase;
        }
    }

    @Override
    public String obtenerValorClaseSueltaTexto(){
        String valor = Integer.toString(this.calcularValorClaseSuelta());
        return "$"+valor;
    }
}
