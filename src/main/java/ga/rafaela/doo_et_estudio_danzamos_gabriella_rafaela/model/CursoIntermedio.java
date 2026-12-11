package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model;

public class CursoIntermedio extends Curso implements ClaseSueltaImpartible{
    // ATRIBUTOS
    private boolean incluyeBarra;
    private boolean requiereZapatillasPunta;

    // CONSTRUCTOR 1
    public CursoIntermedio(String codigoCurso, String nombreCurso, String diaCurso, String horaInicio, int cuposTotales, Profesor profesor, boolean incluyeBarra, boolean requiereZapatillasPunta){
        super(codigoCurso, nombreCurso, diaCurso, horaInicio, cuposTotales,profesor);
        this.incluyeBarra = incluyeBarra;
        this.requiereZapatillasPunta = requiereZapatillasPunta;
    }

    // CONSTRUCTOR 2
    public CursoIntermedio(String codigoCurso, String nombreCurso, String diaCurso, String horaInicio, int cuposTotales, int cuposOcupados, String estado, Profesor profesor, boolean incluyeBarra, boolean requiereZapatillasPunta){
        super(codigoCurso, nombreCurso, diaCurso, horaInicio, cuposTotales, cuposOcupados, estado,profesor);
        this.incluyeBarra = incluyeBarra;
        this.requiereZapatillasPunta = requiereZapatillasPunta;
    }

    // GETTERS Y SETTERS
    public boolean isIncluyeBarra() {
        return incluyeBarra;
    }
    public void setIncluyeBarra(boolean incluyeBarra) {
        this.incluyeBarra = incluyeBarra;
    }
    public boolean isRequiereZapatillasPunta() {
        return requiereZapatillasPunta;
    }
    public void setRequiereZapatillasPunta(boolean requiereZapatillasPunta) {
        this.requiereZapatillasPunta = requiereZapatillasPunta;
    }

    // MÉTODOS HEREDADOS
    public int calcularMensualidad(){
        int mensualidadBase = 30000;
        if(this.incluyeBarra){
            return mensualidadBase + 2000;
        }else{
            return mensualidadBase;
        }
    }

    public String obtenerTipoCurso(){
        return "Intermedio";
    }

    // MÉTODOS INTERFAZ
    @Override
    public int calcularValorClaseSuelta(){
        int valorBase = 8000;
        if (this.incluyeBarra){
            return valorBase + 1000;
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
