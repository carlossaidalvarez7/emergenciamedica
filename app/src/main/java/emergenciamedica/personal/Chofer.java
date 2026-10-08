package emergenciamedica.personal;

import emergenciamedica.Exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.Exceptions.RecursosFaltantesException;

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

    public void ocupar() {
        if(this.getEstado() == EstadoEmpleado.EN_ASISTENCIA) {
            throw new RecursosFaltantesException("El Chofer " + this.getApellido() + " ya está ocupado en otra asistencia");
        }
        if(this.getEstado() == EstadoEmpleado.DE_LICENCIA) {
            throw new RecursosFaltantesException("El chofer no está disponible para trabajar");
        }
        this.setEstado(EstadoEmpleado.EN_ASISTENCIA);
    }

    public void liberar() {
        this.setEstado(EstadoEmpleado.DISPONIBLE);
    }
    
    


    public String getCategoriaLicencia(){
        return categoriaLicencia;
    }

    public void setCategoriaLicencia(String categoriaLicencia){
        this.categoriaLicencia = categoriaLicencia;
    }

}