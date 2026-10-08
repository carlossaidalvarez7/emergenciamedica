package emergenciamedica.personal;

import emergenciamedica.Exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.Exceptions.RecursosFaltantesException;

public class Medico extends  Empleado{

    private String matricula;
    private String especialidad;

	public Medico(String apellido, String nombre, String dni, String legajo, EstadoEmpleado estado, String matricula,
		String especialidad){
        super(apellido , nombre , dni , legajo , estado);
        if(matricula.isBlank()){
            throw new DatoObligatorioFaltanteException("Error legal: El médico debe tener un número de matrícula válido y obligatorio");
        }
		this.matricula = matricula;
		this.especialidad = especialidad;
	} 

    // Método para cuando la Asistencia quiere llevarse a este médico
    public void ocupar() {
        if(this.getEstado() == EstadoEmpleado.EN_ASISTENCIA) {
            throw new RecursosFaltantesException("El Médico " + this.getApellido() + " ya está ocupado en otra asistencia");
        }
        if(this.getEstado() == EstadoEmpleado.DE_LICENCIA) {
            throw new RecursosFaltantesException("El Médico no está disponible para trabajar");
        }
        this.setEstado(EstadoEmpleado.EN_ASISTENCIA);
    }

    public void liberar() {
        this.setEstado(EstadoEmpleado.DISPONIBLE);
    }
    

    
	public String getMatricula(){
        return matricula;
    }

    public String getEspecialidad(){
        return especialidad;
    }

    public void setMatricula(String matricula){
        this.matricula = matricula;
    }

    public void setEspecialidad(String especialidad){
        this.especialidad = especialidad;
    }

}
