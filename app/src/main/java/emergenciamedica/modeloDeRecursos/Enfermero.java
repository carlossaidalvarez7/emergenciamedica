package emergenciamedica.modeloDeRecursos;

public class Enfermero extends Empleado {
    private String matricula;

    public Enfermero(String legajo, EstadoEmpleado estado, String matricula) {
        super(legajo, estado);
        this.matricula = matricula;
    }

}
