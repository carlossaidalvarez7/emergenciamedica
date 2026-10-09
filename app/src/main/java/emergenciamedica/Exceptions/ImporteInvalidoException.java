package emergenciamedica.exceptions;


public class ImporteInvalidoException extends RuntimeException {
    
    public ImporteInvalidoException(String mensaje){
        super(mensaje);
    }
}
