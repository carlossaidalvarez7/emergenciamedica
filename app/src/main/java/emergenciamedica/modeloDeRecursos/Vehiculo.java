package emergenciamedica.modeloDeRecursos;

public class Vehiculo  {
    private String patente;
    private String marca;
    private String modelo;
    private int año;
    private EstadoVehiculo estado;

    public Vehiculo(String patente, String marca,String modelo,int año, EstadoVehiculo estado ){
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.estado = estado;
    }
}
