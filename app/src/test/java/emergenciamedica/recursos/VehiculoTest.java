package emergenciamedica.recursos;

import org.junit.Test;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.RecursosFaltantesException;

import static org.junit.Assert.*;


public class VehiculoTest {

    @Test  
    public void testOcuparYLiberarVehiculoVerificarQueCambieDisponibilidad(){

        Vehiculo vehiculo = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
    
        //Nace disponible
        assertTrue(vehiculo.estaDisponible());
        // Al ocuparlo ya no estA disponible
        vehiculo.ocupar();
        assertFalse(vehiculo.estaDisponible());
        // al liberarlo vuelve a estar disponible
        vehiculo.liberar();
        assertTrue(vehiculo.estaDisponible());
    }

    @Test (expected = RecursosFaltantesException.class)
    public void testOcuparVehiculoEnViajeLanzarExcepcion(){
        Vehiculo vehiculo = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);

        vehiculo.ocupar();

        vehiculo.ocupar();

    }

    @Test (expected = DatoObligatorioFaltanteException.class)
    public void testCrearVehiculoConPatenteVaciaLanzarExcepcio(){
        Vehiculo vehiculo = new Vehiculo(null, "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);

    }

    @Test 
    public void testVerificarMetodoEquals(){
        Vehiculo vehiculo1 = new Vehiculo("AC-149", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Vehiculo vehiculo2 = new Vehiculo("AC-149", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);

        assertTrue(vehiculo1.equals(vehiculo2));
        assertFalse(vehiculo1.equals(null));

    }
}
