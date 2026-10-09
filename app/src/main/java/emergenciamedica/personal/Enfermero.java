package emergenciamedica.personal;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;


public class Enfermero extends Empleado{
    private String matricula;

	public Enfermero(String apellido, String nombre, String dni, String legajo, EstadoEmpleado estado,
		String matricula){
		super(apellido, nombre, dni, legajo, estado);

		if(matricula.isBlank()){
			throw new DatoObligatorioFaltanteException("Error legal: El médico debe tener un número de matrícula válido y obligatorio");
		}

		this.matricula = matricula;
	}

	//METODO EQUALS
	@Override 
	public boolean equals(Object obj){
		 if (this == obj){
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()){
            return false;
        }

		Enfermero enferomeroEquals = (Enfermero) obj;
		return this.getMatricula().equals(enferomeroEquals.getMatricula());
	}

	@Override 
	public int hashCode(){
		return matricula.hashCode();
	}

	public String getMatricula(){
        return matricula;
	}

    public void setMatricula(String matricula){
        this.matricula = matricula;
	}

}