package emergenciamedica.personal;

public class Enfermero extends Empleado{
    private String matricula;

	public Enfermero(String apellido, String nombre, String dni, String legajo, EstadoEmpleado estado,
		String matricula){

		super(apellido, nombre, dni, legajo, estado);
		this.matricula = matricula;
		
	}

	public String getMatricula(){

        return matricula;
    
	}

    public void setMatricula(String matricula){
		
        this.matricula = matricula;
    
	}

}