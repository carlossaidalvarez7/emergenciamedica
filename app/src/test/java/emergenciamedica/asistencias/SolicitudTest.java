package emergenciamedica.asistencias;

import java.time.LocalDateTime;
import java.time.YearMonth;

import org.junit.Test;
import static org.junit.Assert.*;

import emergenciamedica.afiliados.AfiliadoTitular;
import emergenciamedica.afiliados.IntegranteFamiliar;
import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.facturacion.Factura;

public class SolicitudTest{
    
    @Test 
    public void testSolicitudValidaParaTitularAlDiaEsAceptada(){

        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        Factura factura1 = new Factura(YearMonth.of(2026, 3), 15000.0);
    
        factura1.marcarComoPagada();
        titular.agregarFactura(factura1);

        Solicitud solicitud = new Solicitud(LocalDateTime.now(), "Dolor en el pecho ", "Av Belgrano 50", titular, titular);
        assertTrue(solicitud.esValidaParaAtencion());

    }

    @Test 
    public void testSolicitudInvalidaAfiliadoConMoraMayorADosMesesEsRachazada(){

        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        //Factura factura2 = new Factura(YearMonth.of(2026, 3), 15000.0);
    
        titular.agregarFactura(new Factura(YearMonth.of(2026, 1), 15000.0));
        titular.agregarFactura(new Factura(YearMonth.of(2026, 2), 15000.0));
        titular.agregarFactura(new Factura(YearMonth.of(2026, 3), 15000.0));

        /*titular.agregarFactura(factura2);
        titular.agregarFactura(factura2);
        titular.agregarFactura(factura2);*/

        Solicitud solicitud1 = new Solicitud(LocalDateTime.now(), "Dolor en el pecho ", "Av Belgrano 50", titular, titular);
        assertFalse(solicitud1.esValidaParaAtencion());

    }

    @Test (expected = DatoObligatorioFaltanteException.class)
    public void testCrearSolicitudSinUbicacionLanzarExcepcion(){

        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        new Solicitud(LocalDateTime.now(), "Dolor en el pecho ", null, titular, titular);
    
    }

    @Test 
    public void personaNoRegistradaNoPuedeSolicitarAsistencia (){
        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        IntegranteFamiliar personaAjena = new IntegranteFamiliar("Perez", "Carlos", "99887766", "Vecino");
        
        Solicitud solicitud = new Solicitud(LocalDateTime.now(), "Fiebre alta", "Av Belgrano 50", titular, personaAjena);
    
        assertFalse(solicitud.esValidaParaAtencion());

    }

    @Test 
    public void testVerificarGetters(){

        AfiliadoTitular titular = new AfiliadoTitular("Alvarez", "Carlos", "12345678", "AF-01", 10000.0, 3000.0);
        Solicitud solicitud1 = new Solicitud(LocalDateTime.now(), "Urgencia", "Calle 1", titular, titular);

        assertEquals("Urgencia", solicitud1.getMotivo());
        assertEquals("Calle 1", solicitud1.getUbicacion());
        assertEquals(titular, solicitud1.getAfiliado());
        assertEquals(titular, solicitud1.getPaciente());

    }

    @Test
    public void testSolicitudEquals(){

        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        LocalDateTime fecha = LocalDateTime.now();
        Solicitud s1 = new Solicitud(fecha, "Urgencia", "Calle 1", titular, titular);
        Solicitud s2 = new Solicitud(fecha, "Urgencia", "Calle 1", titular, titular);

        assertTrue(s1.equals(s2));

    }

    //test faltante B3
    @Test
    public void testSolicitudIniciaEnEstadoPendiente() {
        AfiliadoTitular titular = new AfiliadoTitular("Alvarez", "Carlos", "12345678", "AF-01", 10000.0, 3000.0);
        Solicitud solicitud = new Solicitud(LocalDateTime.now(), "Urgencia", "Calle 1", titular, titular);

        // Verifica el estado inicial exigido por el punto C1
        assertEquals(EstadoSolicitud.PENDIENTE, solicitud.getEstado());
    }

}
