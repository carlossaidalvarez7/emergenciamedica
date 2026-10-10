package emergenciamedica.recursos;

import org.junit.Test;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.RecursosFaltantesException;

import static org.junit.Assert.*;


public class VehiculoTest {

    @Test  
    public void testOcuparYLiberarVehiculoVerificarQueCambieDisponibilidad(){

        Vehiculo vehiculo = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        assertTrue(vehiculo.estaDisponible());
        vehiculo.ocupar();
        assertFalse(vehiculo.estaDisponible());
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

    @Test
    public void testVehiculoGettersRestantes() {
        Vehiculo v = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        assertEquals("AD1465", v.getPatente());
        assertEquals("Ford", v.getMarca());
        assertEquals("Raptor", v.getModelo());
        assertEquals(2026, v.getAnio());
    }
}
