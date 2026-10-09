package emergenciamedica.personal;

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



}
