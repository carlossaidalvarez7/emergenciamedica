package emergenciamedica.repositorios;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import emergenciamedica.personal.Chofer;
import emergenciamedica.personal.Empleado;
import emergenciamedica.personal.EstadoEmpleado;
import emergenciamedica.personal.Medico;

public class PersonalRepositoryTest {
    
    @Test 
    public void testGuardarYBuscarPersonalExistoso(){
        PersonalRepository repoP1 = new PersonalRepositoryEnMemoria();
        Empleado medico1 = new Medico("Diaz", "Ana", "34567890", "LEG-03", EstadoEmpleado.DISPONIBLE, "MAT-11", "Cardiologia");
        repoP1.guardarPersonal(medico1);

        Empleado almacenar = repoP1.buscarPersonalPorLegajo("LEG-03");
        assertNotNull(almacenar);
        assertEquals("LEG-03", almacenar.getLegajo());

    }

    @Test 
    public void testBuscarPerosnalInexistenteReturnNull(){
        PersonalRepository repoP2 = new PersonalRepositoryEnMemoria();
        Empleado medico2 = new Medico("Diaz", "Ana", "34567890", "LEG-03", EstadoEmpleado.DISPONIBLE, "MAT-11", "Cardiologia");
        
        repoP2.guardarPersonal(medico2);

        Empleado almacenar = repoP2.buscarPersonalPorLegajo("LEG-02");
        assertNull(almacenar);
    }

    @Test (expected = IllegalArgumentException.class)
    public void testGuardarPersonalDuplicadoLanzarExcepcion(){
        PersonalRepository repoP3 = new PersonalRepositoryEnMemoria();
        Empleado medico3 = new Medico("Diaz", "Ana", "34567890", "LEG-03", EstadoEmpleado.DISPONIBLE, "MAT-11", "Cardiologia");
        Empleado medico4 = new Medico("Diaz", "Ana", "34567890", "LEG-03", EstadoEmpleado.DISPONIBLE, "MAT-11", "Cardiologia");
        
        repoP3.guardarPersonal(medico3);
        repoP3.guardarPersonal(medico4);
    }

    @Test
    public void testColeccionVacia_RetornaListasVacias() {
        PersonalRepository repo4 = new PersonalRepositoryEnMemoria();

        assertTrue(repo4.medicosDisponibles().isEmpty());
        assertTrue(repo4.choferesDisponibles().isEmpty());
        assertTrue(repo4.enfermerosDisponible().isEmpty());
    }


    @Test 
    public void testFiltrarPorDisponibilidadPersonal(){
        PersonalRepository repo5 = new PersonalRepositoryEnMemoria();
        Medico docLibre = new Medico("Diaz", "Ana", "34567890", "LEG-01", EstadoEmpleado.DISPONIBLE, "MAT-11", "Clinica");
        Medico docLicencia = new Medico("Perez", "Juan", "12345678", "LEG-02", EstadoEmpleado.DE_LICENCIA, "MAT-22", "Cirugia");
        Chofer choferLibre = new Chofer("Sosa", "Luis", "45678901", "LEG-03", EstadoEmpleado.DISPONIBLE, "Cat-B");
        
        repo5.guardarPersonal(docLibre);
        repo5.guardarPersonal(docLicencia);
        repo5.guardarPersonal(choferLibre);

        List<Medico> medicos = repo5.medicosDisponibles();

        assertEquals(1, medicos.size());
        assertEquals("LEG-01", medicos.get(0).getLegajo());
        
    
    }

}
