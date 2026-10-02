package emergenciamedica.personal;

import emergenciamedica.Exceptions.DatoObligatorioFaltanteException;

public class Chofer extends  Empleado{

    private String categoriaLicencia;

    public Chofer(String apellido , String nombre , String dni , String legajo, EstadoEmpleado estado, 
        String categoriaLicencia){
        super(apellido, nombre, dni, legajo, estado);

        if(categoriaLicencia == null || categoriaLicencia.isBlank()){
            throw new DatoObligatorioFaltanteException("El chofer requiere una categoría de licencia de conducir obligatoriamente");
        }
        this.categoriaLicencia = categoriaLicencia;
    
    }

    public String getCategoriaLicencia(){
        return categoriaLicencia;
    }

    public void setCategoriaLicencia(String categoriaLicencia){
        this.categoriaLicencia = categoriaLicencia;
    }

}