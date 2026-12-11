package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model;

public class Profesor {
    // ATRIBUTOS
    private String rut;
    private String nombre;
    private int telefono;

    // CONSTRUCTOR
    public Profesor(String rut, String nombre, int telefono){
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
    }

    // GETTERS Y SETTERS
    public String getRut() {
        return rut;
    }
    // CAMBIO FORMATO RUT: '12.345.678-K' A '12345678K'
    public void setRut(String rut) {
        if (rut != null && (rut.length() == 8 || rut.length() == 9)){
            this.rut = rut;
        }else{
            throw new IllegalArgumentException("El RUT debe ir sin puntos ni guión (ej. '12345678K').");
        }
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }else{
            this.nombre = nombre;
        }
    }
    public int getTelefono() {
        return telefono;
    }
    public void setTelefono(int telefono) {
        if (telefono > 0 && Integer.toString(telefono).length() == 9){
            this.telefono = telefono;
        }else{
            throw new IllegalArgumentException("El teléfono debe ser 9 dígitos sin símbolos (ej. '912345678').");
        }
    }

    // MÉTODOS TO STRING PARA VISUALIZAR EN TABLA
    @Override
    public String toString(){
        return this.nombre;
    }
}