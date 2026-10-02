package emergenciamedica.personal;
import emergenciamedica.Exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.afiliados.Persona;

public abstract class Empleado extends Persona{
    
    private String legajo;
    private EstadoEmpleado estado;

    public Empleado(String apellido , String nombre , String dni , String legajo, EstadoEmpleado estado) {  
        super(apellido , nombre , dni);

        if(legajo.isBlank()){
            throw new DatoObligatorioFaltanteException("El número de legajo es obligatorio para registrar un empleado");
        }

        if(estado == null){
            throw new DatoObligatorioFaltanteException("El empleado debe tener un estado inicial asignado");
        }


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