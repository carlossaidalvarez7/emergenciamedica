package emergenciamedica.personal;

import java.util.ArrayList;
import java.util.List;

import emergenciamedica.asistencias.Asistencia;

public class Medico extends  Empleado{
    private String matricula;
    private String especialidad;


	public Medico(String apellido, String nombre, String dni, String legajo, EstadoEmpleado estado, String matricula,
			String especialidad) {
		super(apellido, nombre, dni, legajo, estado);
		this.matricula = matricula;
		this.especialidad = especialidad;
	}

    

}
