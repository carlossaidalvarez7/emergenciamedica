package emergenciamedica.personal;
import emergenciamedica.afiliados.Persona;

public abstract class Empleado extends Persona{
    
    private String legajo;
    private EstadoEmpleado estado;

    public Empleado(String apellido , String nombre , String dni , String legajo, EstadoEmpleado estado) {
        
        super(apellido , nombre , dni);
        this.legajo = legajo;
        this.estado = estado;

    }

    public String getLegajo(){

        return legajo;
        
    }
    public EstadoEmpleado getEstado(){

        return estado;

    }

    public void setLegajo(String legajo){

        this.legajo = legajo;

    }
    public void setEstado(EstadoEmpleado estado){

        this.estado = estado;
        
    }
    
}