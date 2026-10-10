package emergenciamedica.personal;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.RecursosFaltantesException;

public class EmpleadoTest {
    
    @Test (expected = RecursosFaltantesException.class)
    public void testEmpleadoDeLicenciaNoSePuedeOcuparLanzarExcepcion(){
        Empleado empleado1 = new Medico("Lopez", "Eduardo", "12345678", "LEG-13", EstadoEmpleado.DE_LICENCIA, "MED-01", "Pediatría");
        empleado1.ocupar();
   
    }

    @Test (expected = DatoObligatorioFaltanteException.class)
    public void testCrearMedicoSinMatriculaLanzarExcepcion(){
        Empleado Medico1 = new Medico("Lopez", "Eduardo", "12345678", "LEG-13", EstadoEmpleado.DE_LICENCIA, null, "Pediatría");

    }

    @Test 
    public void testSubClaseesDePersonalySusDatos() {
      
        Administrativo administrativo1 = new Administrativo("Perez", "Juan", "12345678", "LEG-01", EstadoEmpleado.DISPONIBLE);
        assertNotNull(administrativo1);
       
        Enfermero enfermero1 = new Enfermero("Martinez", "Ramon", "12345678", "LEG-04", EstadoEmpleado.DISPONIBLE, "ENF-55");
        Enfermero enfermero2 = new Enfermero("Martinez", "Ramon", "45678901", "LEG-04", EstadoEmpleado.DISPONIBLE, "ENF-55");
        assertEquals("ENF-55", enfermero1.getMatricula());
        assertTrue(enfermero1.equals(enfermero2));
     
        Chofer chofer = new Chofer("Gomez", "Luis", "23456789", "LEG-02", EstadoEmpleado.DISPONIBLE, "Cat-B");
        assertEquals("Cat-B", chofer.getCategoriaLicencia());
    
        Medico medico = new Medico("Diaz", "Ana", "34567890", "LEG-03", EstadoEmpleado.DISPONIBLE, "MAT-11", "Cardiologia");
        assertEquals("MAT-11", medico.getMatricula());
        assertEquals("Cardiologia", medico.getEspecialidad());
    }

}
