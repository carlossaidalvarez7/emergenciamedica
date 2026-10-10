package emergenciamedica.asistencias;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import java.time.LocalDateTime;

import org.junit.Test;

public class RegistroAsistenciaTest {
    
    @Test
    public void testCrearRegistroExitosoYEquals() {
        LocalDateTime ahora = LocalDateTime.now();
        RegistroAsistencia registroAsistencia1 = new RegistroAsistencia(ahora, "Llegada", "Móvil en domicilio");
        RegistroAsistencia registroAsistencia2 = new RegistroAsistencia(ahora, "Llegada", "Móvil en domicilio");
        assertEquals("Llegada", registroAsistencia1.getAccion());
        assertEquals("Móvil en domicilio", registroAsistencia1.getDescripcion());
        assertEquals(ahora, registroAsistencia1.getFechaHora());
        assertTrue(registroAsistencia1.equals(registroAsistencia2));
    }

    @Test (expected = DatoObligatorioFaltanteException.class)
    public void testRegistroSinFechaLanzarExcepcion(){
        RegistroAsistencia registroAsistencia1 = new RegistroAsistencia(null, "Llegada", "Móvil en domicilio");
    }


    @Test(expected = DatoObligatorioFaltanteException.class)
    public void testRegistroSinDescripcionLanzaExcepcion() {
        RegistroAsistencia registroAsistencia2 = new RegistroAsistencia(LocalDateTime.now(), "Llegada", "");
    }
}
