package emergenciamedica.modeloDeRecursos;

public class Medico extends  Empleado{
    private String matricula;
    private String especialidad;

    public  Medico(String legajo, EstadoEmpleado estado , String matricula, String especialidad){
        super(legajo, estado);
        this.matricula = matricula;
        this.especialidad = especialidad;
    }

}
