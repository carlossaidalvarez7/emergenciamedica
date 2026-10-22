package emergenciamedica.afiliados;

import java.time.YearMonth;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import emergenciamedica.asistencias.Solicitud;
import emergenciamedica.facturacion.EstadoFactura;
import emergenciamedica.facturacion.Factura;
import emergenciamedica.facturacion.Pago;

import static org.junit.Assert.*;

import java.time.LocalDateTime;
import java.time.YearMonth;

public class AfiliadoTest {
    
    @Test 
    public void calcularAbonoIncluyeTitularEIntegrantes(){
        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        IntegranteFamiliar integrante1 = new IntegranteFamiliar("Morales", "Oscar", "15568789", "Padre");
        IntegranteFamiliar hijo1 = new IntegranteFamiliar("Gomez", "Lucas", "45678901", "Hijo");
        titular.agregarFamiliar(integrante1);
        titular.agregarFamiliar(hijo1);

        double totalCalculado = titular.calcularImporteAbono();
    
        assertEquals(16000, totalCalculado, 0.01);
    }
    
    @Test 
    public void registrarPagoActualizaSituacionDelAfiliado(){
        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        Factura factura1 = new Factura(YearMonth.of(2026, 3), 15000.0);
        Factura factura2 = new Factura(YearMonth.of(2026, 4), 15000.0);
        Factura factura3 = new Factura(YearMonth.of(2026, 5), 15000.0);

        titular.agregarFactura(factura1);
        titular.agregarFactura(factura2);
        titular.agregarFactura(factura3);

        assertFalse(titular.puedeSolicitarAsistencia());

        //registramos el pago de una factura
        Pago pago = new Pago(LocalDateTime.now(), 15000.0, factura1);
        assertEquals(EstadoFactura.PAGADA, factura1.getEstado());

        assertTrue(titular.puedeSolicitarAsistencia());

        //verificamos que la solicitud sea aceptada
        Solicitud solicitud = new Solicitud(LocalDateTime.now(), "urgencia", "Calle 1", titular, titular);
        assertTrue(solicitud.esValidaParaAtencion());
    }


    @Test 
    public void testPuedeSolicictarAsistenciaSinDeudaHabilitado(){
        
        AfiliadoTitular afiliado2 = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        assertTrue(afiliado2.puedeSolicitarAsistencia());

    }

    @Test 
    public void afiliadoConDosMesesDeMoraPuedeSolicitarAsistencia(){
        AfiliadoTitular afiliado3 = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        Factura factura1 = new Factura(YearMonth.of(2026, 3), 15000.0);
        Factura factura2 = new Factura(YearMonth.of(2026, 4), 15000.0);
        
        afiliado3.agregarFactura(factura1);
        afiliado3.agregarFactura(factura2);

        // con 2 facturas pendientes/impagas debe seguir habilitado para pedir una asistencia
        assertTrue(afiliado3.puedeSolicitarAsistencia());

    }

    @Test 
    public void afiliadoConTresMesesDeMoraNoPuedeSolicitarAsistencia(){
        AfiliadoTitular afiliado4 = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        
        Factura factura1 = new Factura(YearMonth.of(2026, 3), 15000.0);
        Factura factura2 = new Factura(YearMonth.of(2026, 4), 15000.0);
        Factura factura3 = new Factura(YearMonth.of(2026, 5), 15000.0);

        afiliado4.agregarFactura(factura1);
        afiliado4.agregarFactura(factura2);
        afiliado4.agregarFactura(factura3);

        assertFalse(afiliado4.puedeSolicitarAsistencia());

    }


    @Test 
    public void integranteHabilitadoDelGrupoFamiliarPuedeSolicitarAsistencia(){
        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        IntegranteFamiliar primo = new IntegranteFamiliar("Morales", "Oscar", "15568789", "Primo");
        IntegranteFamiliar desconocido = new IntegranteFamiliar("Gomez", "Lucas", "45678901", "Hijo");

        titular.agregarFamiliar(primo);

        assertTrue(titular.perteneceAlGrupo(primo));

        assertFalse(titular.perteneceAlGrupo(desconocido));

    }

    @Test
    public void testAfiliadoTitularGetters(){

        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "AF-999", 10000.0, 3000.0);
        assertEquals("AF-999", titular.getNumeroAfiliado());
        assertEquals(10000.0, titular.getTarifaBase(), 0.01);
        assertEquals(3000.0, titular.getTarifaFamiliar(), 0.01);
        assertNotNull(titular.getHistorialFacturas());
        assertNotNull(titular.getGrupoFamiliar());

    }

    @Test
    public void testAfiliadoTitularSettersRestantes(){

        AfiliadoTitular t = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        t.setNumeroAfiliado("A-999");
        t.setTarifaBase(15000.0);
        t.setTarifaFamiliar(4000.0);

        assertEquals("A-999", t.getNumeroAfiliado());
        assertEquals(15000.0, t.getTarifaBase(), 0.01);
        assertEquals(4000.0, t.getTarifaFamiliar(), 0.01);

    }

}
