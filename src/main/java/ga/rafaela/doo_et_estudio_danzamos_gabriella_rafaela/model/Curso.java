package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model;

public abstract class Curso {
    //ATRIBUTOS
    private int id;
    private String codigoCurso;
    private String nombreCurso;
    private String diaCurso;
    private String horaInicio;
    private int cuposTotales;
    private int cuposOcupados;
    private String estado;
    private Profesor profesor;

    // CONSTRUCTOR 1
    public Curso(String codigoCurso, String nombreCurso, String diaCurso, String horaInicio, int cuposTotales, Profesor profesor){
        setCodigoCurso(codigoCurso);
        setNombreCurso(nombreCurso);
        setDiaCurso(diaCurso);
        setHoraInicio(horaInicio);
        setCuposTotales(cuposTotales);
        this.cuposOcupados = 0;
        this.estado = "Programado";
        setProfesor(profesor);
    }

    // CONSTRUCTOR 2
    public Curso(String codigoCurso, String nombreCurso, String diaCurso, String horaInicio, int cuposTotales, int cuposOcupados, String estado, Profesor profesor){
        setCodigoCurso(codigoCurso);
        setNombreCurso(nombreCurso);
        setDiaCurso(diaCurso);
        setHoraInicio(horaInicio);
        setCuposTotales(cuposTotales);
        setCuposOcupados(cuposOcupados);
        setEstado(estado);
        setProfesor(profesor);
    }

    // GETTERS Y SETTERS
    public int getId() {
        return id;
    }
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El id no puede ser negativo.");
        }else{
            this.id = id;
        }
    }
    public String getCodigoCurso() {
        return codigoCurso;
    }
    public void setCodigoCurso(String codigoCurso) {
        if (codigoCurso == null || codigoCurso.isBlank()){
            throw new IllegalArgumentException("El código del curso no puede estar vacío.");
        }else if (codigoCurso.length() != 7) {
            throw new IllegalArgumentException("El formato del código debe ser 'CED-000'.");
        }else{
            this.codigoCurso = codigoCurso;
        }
    }
    public String getNombreCurso() {
        return nombreCurso;
    }
    public void setNombreCurso(String nombreCurso) {
        if (nombreCurso == null || nombreCurso.isBlank()){
            throw new IllegalArgumentException("El nombre del curso no puede estar vacío.");
        }else{
            this.nombreCurso = nombreCurso;
        }
    }
    public String getDiaCurso() {
        return diaCurso;
    }
    // CAMBIO DÍAS PERMITIDOS: MIE-SAB > MIE-DOM
    public void setDiaCurso(String diaCurso) {
        if (diaCurso == null || (!diaCurso.equals("Miércoles") && !diaCurso.equals("Jueves") && !diaCurso.equals("Viernes") && !diaCurso.equals("Sábado") && !diaCurso.equals("Domingo")) ){
            throw new IllegalArgumentException("Día inválido. Los cursos se imparten de Miércoles a Domingo.");
        }else {
            this.diaCurso = diaCurso;
        }
    }
    public String getHoraInicio() {
        return horaInicio;
    }
    public void setHoraInicio(String horaInicio) {
        if (horaInicio == null || horaInicio.isBlank()){
            throw new IllegalArgumentException("La hora de inicio no puede estar vacía.");
        } else if (horaInicio.length() != 5) {
            throw new IllegalArgumentException("El formato de hora debe ser '00:00'.");
        }else{
            this.horaInicio = horaInicio;
        }
    }
    public int getCuposTotales() {
        return cuposTotales;
    }
    public void setCuposTotales(int cuposTotales) {
        if (cuposTotales < 1 || 50 < cuposTotales){
            throw new IllegalArgumentException("El número de cupos totales debe ser mínimo 1 y máximo 50.");
        }else{
            this.cuposTotales = cuposTotales;
        }
    }
    public int getCuposOcupados() {
        return cuposOcupados;
    }
    public void setCuposOcupados(int cuposOcupados) {
        if (cuposOcupados < 0){
            throw new IllegalArgumentException("Los cupos ocupados no pueden ser negativos.");
        }

        if (cuposOcupados > this.cuposTotales){
            throw new IllegalArgumentException("Los cupos ocupados no pueden superar los cupos totales del curso.");
        }else{
            this.cuposOcupados = cuposOcupados;
        }
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        if (estado == null || (!estado.equals("Programado") && !estado.equals("En Curso") && !estado.equals("Finalizado") && !estado.equals("Cancelado")) ){
            throw new IllegalArgumentException("Estado de curso inválido.");
        }else {
            this.estado = estado;
        }
    }
    public Profesor getProfesor() {
        return profesor;
    }
    public void setProfesor(Profesor profesor) {
        if(profesor == null){
            throw new IllegalArgumentException("El curso debe tener un profesor.");
        }else {
            this.profesor = profesor;
        }
    }

    // MÉTODOS ADICIONALES (PSEUDO GETTERS)
    public String obtenerNombreProfesor(){
        return profesor.getNombre();
    }
    public String obtenerMensualidadTexto(){
        String mensualidad = Integer.toString(this.calcularMensualidad());
        return "$"+mensualidad;
    }

    // MÉTODOS ABSTRACTOS
    public abstract int calcularMensualidad();
    public abstract String obtenerTipoCurso();

}
