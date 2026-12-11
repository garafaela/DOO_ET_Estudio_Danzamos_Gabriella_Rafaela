package ga.rafaela.doo_et_estudio_danzamos_gabriella_rafaela.dao;

public class PersistenciaException extends RuntimeException {
    public PersistenciaException(String mensaje) {
        super(mensaje);
    }
    public PersistenciaException(String mensaje, Throwable causa){super(mensaje,causa);}
}