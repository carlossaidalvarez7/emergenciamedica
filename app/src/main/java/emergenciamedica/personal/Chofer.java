package emergenciamedica.personal;

public class Chofer extends  Empleado{

    private String categoriaLicencia;

    public Chofer(String apellido , String nombre , String dni , String legajo, EstadoEmpleado estado, 
        String categoriaLicencia){
        
        super(apellido, nombre, dni, legajo, estado);
        this.categoriaLicencia = categoriaLicencia;
    
    }

    public String getCategoriaLicencia(){

        return categoriaLicencia;

    }

    public void setCategoriaLicencia(String categoriaLicencia){

        this.categoriaLicencia = categoriaLicencia;
        
    }

}