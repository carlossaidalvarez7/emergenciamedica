package emergenciamedica.afiliados;

public class IntegranteFamiliar extends Persona{
    
    private String parentesco;

    public IntegranteFamiliar(String apellido , String nombre , String dni , String parentesco){

        super(apellido , nombre , dni);
        this.parentesco = parentesco;

    }

    public String getParentesco(){

        return this.parentesco;

    }

    public void setParentesco(String parentesco){
        
        this.parentesco = parentesco;
    
    }
    
}