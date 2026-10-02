package emergenciamedica.Exceptions;

public class DatoObligatorioFaltanteException extends  RuntimeException{

    public DatoObligatorioFaltanteException(String mensaje){
        super(mensaje);
    }
}