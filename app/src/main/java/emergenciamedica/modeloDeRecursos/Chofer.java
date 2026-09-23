package emergenciamedica.modeloDeRecursos;

public class Chofer extends  Empleado{
    private String categoriaLicencia;

    public Chofer(String legajo, EstadoEmpleado estado, String categoriaLicencia) {
        super(legajo, estado);
        this.categoriaLicencia = categoriaLicencia;
    }

    
}
