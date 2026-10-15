package emergenciamedica.afiliados;

import java.util.Objects;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;

public class IntegranteFamiliar extends Persona{
    
    private String parentesco;

    public IntegranteFamiliar(String apellido , String nombre , String dni , String parentesco){
        super(apellido , nombre , dni);

        if(parentesco == null || parentesco.isBlank()){
            throw new DatoObligatorioFaltanteException("Se debe especificar el parentesco del integrante familiar obligatoriamente");
        }
        this.parentesco = parentesco;
    }

    // METODO EQUALS
    @Override 
    public boolean equals(Object obj){
        if (this == obj){
            return true;
            }
        if(obj == null || this.getClass() != obj.getClass()){
            return false;
            }

        IntegranteFamiliar integranteEquals = (IntegranteFamiliar) obj; //casteo

        return this.getDni().equals(integranteEquals.getDni());
    }

    @Override
    public int hashCode(){
    
        return Objects.hash(getDni());
    
    }

    public String getParentesco(){
        return this.parentesco;
    }

    public void setParentesco(String parentesco){
        this.parentesco = parentesco;
    }
    
}