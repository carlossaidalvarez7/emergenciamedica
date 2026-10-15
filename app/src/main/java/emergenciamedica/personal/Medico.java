package emergenciamedica.personal;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;

public class Medico extends  Empleado{

    private String matricula;
    private String especialidad;

	public Medico(String apellido, String nombre, String dni, String legajo, EstadoEmpleado estado, String matricula,
		String especialidad){
        super(apellido , nombre , dni , legajo , estado);
        if(matricula == null || matricula.isBlank()){
            throw new DatoObligatorioFaltanteException("Error legal: El médico debe tener un número de matrícula válido y obligatorio");
        }
		this.matricula = matricula;
		this.especialidad = especialidad;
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
