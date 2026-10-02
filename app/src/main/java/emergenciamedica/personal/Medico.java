package emergenciamedica.personal;

public class Medico extends  Empleado{

    private String matricula;
    private String especialidad;

	public Medico(String apellido, String nombre, String dni, String legajo, EstadoEmpleado estado, String matricula,
			String especialidad){
				
		super(apellido , nombre , dni , legajo , estado);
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
