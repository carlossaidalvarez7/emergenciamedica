package emergenciamedica.repositorios;

import java.util.List;

import emergenciamedica.recursos.Vehiculo;

public interface VehiculoRepository {

    void guardarVehiculo(Vehiculo unVehiculo);
    Vehiculo buscarPorPatente(String patenteBuscar);
    boolean existeVehiculo(String patente);    
    List<Vehiculo> obtenerVehiculosDisponibles();
}
