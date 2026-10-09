package emergenciamedica.exceptions;

public class DatoObligatorioFaltanteException extends  RuntimeException{

    public DatoObligatorioFaltanteException(String mensaje){
        super(mensaje);
    }
}