package emergenciamedica.personal;
import emergenciamedica.afiliados.Persona;
import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.RecursosFaltantesException;
import emergenciamedica.recursos.RecursoAsignable;

public abstract class Empleado extends Persona implements RecursoAsignable{
    
    private String legajo;
    private EstadoEmpleado estado;

    public Empleado(String apellido , String nombre , String dni , String legajo, EstadoEmpleado estado){  

        super(apellido , nombre , dni);

        if(legajo == null || legajo.isBlank()){

            throw new DatoObligatorioFaltanteException("El número de legajo es obligatorio para registrar un empleado");
        
        }

        if(estado == null){

            throw new DatoObligatorioFaltanteException("El empleado debe tener un estado inicial asignado");
        
        }

        this.legajo = legajo;
        this.estado = estado;

    }

    @Override 
    public boolean estaDisponible(){

        return this.estado == EstadoEmpleado.DISPONIBLE;

    }

    @Override
    public void ocupar(){

        if(!estaDisponible()){

            throw new RecursosFaltantesException("El empleado no esta disponible");

        }

        this.estado = EstadoEmpleado.EN_ASISTENCIA;

    }

    @Override
    public void liberar(){

        this.estado = EstadoEmpleado.DISPONIBLE;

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