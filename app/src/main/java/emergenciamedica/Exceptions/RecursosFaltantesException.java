package emergenciamedica.exceptions;

public class RecursosFaltantesException extends  RuntimeException{
    
    public RecursosFaltantesException(String mensaje){
        super(mensaje);
    }
}
