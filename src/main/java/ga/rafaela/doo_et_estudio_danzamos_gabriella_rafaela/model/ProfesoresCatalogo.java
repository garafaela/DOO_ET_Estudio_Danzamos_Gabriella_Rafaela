package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.model;

import java.util.ArrayList;
import java.util.List;

public class ProfesoresCatalogo {
    // ATRIBUTOS
    private List<Profesor> profesores = new ArrayList<>();

    // CONSTRUCTOR CREA AUTOMÁTICAMENTE CATÁLOGO PREDETERMINADO
    public ProfesoresCatalogo(){
        this.crearCatalogoPredeterminado();
    }

    // MÉTODOS AUXILIAR: CREA AUTOMÁTICAMENTE UN CATÁLOGO PREDETERMINADO (IGUAL QUE TABLA SQL)
    public void crearCatalogoPredeterminado(){
        this.profesores.clear();
        Profesor gaby = new Profesor("265832288","Gaby Rafaela",933004630);
        Profesor eric = new Profesor("12345678K","Eric Danzarín",922224444);
        Profesor amanda = new Profesor("198765430","Amanda La Queen",912345678);
        this.profesores.add(gaby);
        this.profesores.add(eric);
        this.profesores.add(amanda);
    }

    // MÉTODOS ADICIONALES QUE PODRÍAN SERVIR EN UN FUTURO PARA IMPLEMENTAR REGISTRO/GESTIÓN DE PROFESORES
    public List<Profesor> obtenerTodos(){
        List<Profesor> copiaTodos = new ArrayList<>(this.profesores);
        return copiaTodos;
    }

    // SIRVE AL MAPEAR EL CURSO PARA LINKEARLO AL PROFE
    public Profesor buscarRut(String rut){
        if (rut == null || rut.isBlank()){
            throw new IllegalArgumentException("El RUT del profesor no debe estar vacío.");
        }

        for(Profesor profe : this.profesores){
            if (profe.getRut().equals(rut)){
                return profe;
            }
        }
        throw new IllegalArgumentException("No se encontró el profesor asociado al RUT.");
    }
}

