package emergenciamedica.Exceptions;

public class RecursosFaltantesException extends  RuntimeException{
    
    public RecursosFaltantesException(String mensaje){
        super(mensaje);
    }
}
