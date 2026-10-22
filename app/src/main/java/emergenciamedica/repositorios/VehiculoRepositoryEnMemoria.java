package emergenciamedica.repositorios;

import java.util.ArrayList;
import java.util.List;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.recursos.Vehiculo;

public class VehiculoRepositoryEnMemoria implements VehiculoRepository {

    private List<Vehiculo> vehiculos;

    public VehiculoRepositoryEnMemoria(){
        this.vehiculos = new ArrayList<>();
    }

    @Override 
    public void guardarVehiculo(Vehiculo unVehiculo){
        if(unVehiculo == null){
            throw new DatoObligatorioFaltanteException("El vehículo a guardar es obligatorio");

        }

        if(existeVehiculo(unVehiculo.getPatente())){ //es como un equals
            throw new IllegalArgumentException("Ya existe un vehículo registrado con la patente:" + unVehiculo.getPatente());
        }
        this.vehiculos.add(unVehiculo);
    
    }

    @Override 
    public Vehiculo buscarPorPatente(String patenteBuscar){
        if(patenteBuscar == null || patenteBuscar.isBlank()){
            throw new DatoObligatorioFaltanteException("Es importante poner una patente valida ");
        }

        for(Vehiculo v : vehiculos){
            if(v.getPatente().equals(patenteBuscar)){
                return v;
            }
        }

        return null;
    }

    @Override 
    public boolean existeVehiculo(String patente){
        if(buscarPorPatente(patente) != null){
            return true;
        }
        return false;
    }

    @Override 
    public List<Vehiculo> obtenerVehiculosDisponibles(){

        List<Vehiculo> disponibles = new ArrayList<>();

        for(Vehiculo v : this.vehiculos){
            if(v.estaDisponible()){
                disponibles.add(v);
            }
        }
        return disponibles;
    }

    
}
