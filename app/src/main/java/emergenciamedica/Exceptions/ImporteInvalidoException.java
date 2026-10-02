package emergenciamedica.Exceptions;


public class ImporteInvalidoException extends RuntimeException {
    
    public ImporteInvalidoException(String mensaje){
        super(mensaje);
    }
}
