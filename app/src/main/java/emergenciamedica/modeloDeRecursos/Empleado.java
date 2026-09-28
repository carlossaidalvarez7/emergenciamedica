package emergenciamedica.modeloDeRecursos;

public class Empleado {
    private String legajo;
    private EstadoEmpleado estado;



    public Empleado(String legajo, EstadoEmpleado estado) {
        this.legajo = legajo;
        this.estado = estado;
    }


}
