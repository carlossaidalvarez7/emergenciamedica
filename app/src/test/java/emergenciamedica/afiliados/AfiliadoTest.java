package emergenciamedica.afiliados;

import java.time.YearMonth;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import emergenciamedica.facturacion.EstadoFactura;
import emergenciamedica.facturacion.Factura;

public class AfiliadoTest{
    
    @Test 
    public void testCalcularImporteAbonoConFamiliares(){

        AfiliadoTitular titular = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        IntegranteFamiliar integrante1 = new IntegranteFamiliar("Morales", "Oscar", "15568789", "Padre");
        IntegranteFamiliar hijo1 = new IntegranteFamiliar("Gomez", "Lucas", "45678901", "Hijo");
        titular.agregarFamiliar(integrante1);
        titular.agregarFamiliar(hijo1);

        double totalCalculado = titular.calcularImporteAbono();
    
        assertEquals(16000, totalCalculado, 0.01);

    }

    @Test 
    public void testPuedeSolicictarAsistenciaSinDeudaHabilitado(){
        
        AfiliadoTitular afiliado2 = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        assertTrue(afiliado2.puedeSolicitarAsistencia());

    }

    @Test 
    public void testPuedeSolicitarAsistenciaConDosFacturasImpagasHabilitado(){

        AfiliadoTitular afiliado3 = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        Factura factura1 = new Factura(YearMonth.of(2026, 3), 15000.0, EstadoFactura.PENDIENTE);
        Factura factura2 = new Factura(YearMonth.of(2026, 4), 15000.0, EstadoFactura.PENDIENTE);
        
        afiliado3.agregarFactura(factura1);
        afiliado3.agregarFactura(factura2);

        // con 2 facturas pendientes/impagas debe seguir habilitado para pedir una asistencia
        assertTrue(afiliado3.puedeSolicitarAsistencia());

    }

    @Test 
    public void testVerificarSiPuedeSolicitarAsistenciaConMasDeDosFacturasImpagas(){

        AfiliadoTitular afiliado4 = new AfiliadoTitular("Gomez", "Juan", "12345678", "A-001", 10000.0, 3000.0);
        
        Factura factura1 = new Factura(YearMonth.of(2026, 3), 15000.0, EstadoFactura.PENDIENTE);
        Factura factura2 = new Factura(YearMonth.of(2026, 4), 15000.0, EstadoFactura.PENDIENTE);
        Factura factura3 = new Factura(YearMonth.of(2026, 5), 15000.0, EstadoFactura.PENDIENTE);

        afiliado4.agregarFactura(factura1);
        afiliado4.agregarFactura(factura2);
        afiliado4.agregarFactura(factura3);

        assertFalse(afiliado4.puedeSolicitarAsistencia());

    }


    @Test 
    public void testPerteneceAlGrupoFamiliarRegistradoYNoRegistrado(){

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