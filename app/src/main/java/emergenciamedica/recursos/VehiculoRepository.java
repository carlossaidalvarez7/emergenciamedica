package emergenciamedica.recursos;

import java.util.List;

public interface VehiculoRepository {

    void guardarVehiculo(Vehiculo unVehiculo);
    Vehiculo buscarPorPatente(String patenteBuscar);
    boolean existeVehiculo(String patente);    
    List<Vehiculo> obtenerVehiculosDisponibles();
}
