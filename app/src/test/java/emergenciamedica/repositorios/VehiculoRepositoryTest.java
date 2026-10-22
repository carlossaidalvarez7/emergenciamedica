package emergenciamedica.repositorios;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import emergenciamedica.recursos.EstadoVehiculo;
import emergenciamedica.recursos.Vehiculo;
import emergenciamedica.repositorios.VehiculoRepository;
import emergenciamedica.repositorios.VehiculoRepositoryEnMemoria;

public class VehiculoRepositoryTest {
    
    @Test 
    public void testGuardarYBuscarVehiculo_Exitoso(){
        VehiculoRepository repo = new VehiculoRepositoryEnMemoria();

        Vehiculo vehiculo1 = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        repo.guardarVehiculo(vehiculo1);
    
        
        Vehiculo encontrado = repo.buscarPorPatente("AD1465");
        assertNotNull(encontrado);
        assertEquals("AD1465", encontrado.getPatente());
    }

    @Test 
    public void testBuscarVehiculoInexistenteRetornaNull(){
        VehiculoRepository repo2 = new VehiculoRepositoryEnMemoria();
        Vehiculo vehiculo2 = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        repo2.guardarVehiculo(vehiculo2);

        Vehiculo resultado = repo2.buscarPorPatente("ZZ999");

        assertNull(resultado);
    
    
    }


    @Test (expected = IllegalArgumentException.class)
    public void testGuardarVehiculosDuplicadosLanzarExcepcion(){
        VehiculoRepository repo = new VehiculoRepositoryEnMemoria();
        Vehiculo vehiculo3 = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Vehiculo vehiculo4 = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
    
        repo.guardarVehiculo(vehiculo3);
        repo.guardarVehiculo(vehiculo4);
    }

    @Test
    public void testObtenerDisponibles_ColeccionVacia_RetornaListaVacia() {
        VehiculoRepository repo = new VehiculoRepositoryEnMemoria();

        // no guardamos ningun vehiculo
        List<Vehiculo> disponibles = repo.obtenerVehiculosDisponibles();

        // debe devolver una lista vacia no null ni error
        assertTrue(disponibles.isEmpty());
    }

    @Test
    public void testObtenerDisponibles_FiltraSoloLosDisponibles() {
        VehiculoRepository repo = new VehiculoRepositoryEnMemoria();

        Vehiculo libre = new Vehiculo("AD1465", "Ford", "Raptor", 2026, EstadoVehiculo.DISPONIBLE);
        Vehiculo roto = new Vehiculo("ZZ999", "Renault", "Kangoo", 2020, EstadoVehiculo.EN_TALLER);

        repo.guardarVehiculo(libre);
        repo.guardarVehiculo(roto);

        List<Vehiculo> disponibles = repo.obtenerVehiculosDisponibles();

        // solo debe haber 1 solo vehículo disponible en la lista
        assertEquals(1, disponibles.size());
        assertEquals("AD1465", disponibles.get(0).getPatente());
    }



    
}
