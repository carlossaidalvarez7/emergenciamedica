package emergenciamedica.facturacion;

import java.time.LocalDateTime;
import java.time.YearMonth;
import static org.junit.Assert.*;
import org.junit.Test;

import emergenciamedica.exceptions.ImporteInvalidoException;

public class PagoTest {
    
    @Test 
    public void testCrearPagoDeFacturaYMarcarlaComoPagada(){
        Factura factura = new Factura(YearMonth.of(2026, 4), 10000.0);
        Pago pagarFactura = new Pago(LocalDateTime.now(), 10000.0, factura);
        
        assertEquals(EstadoFactura.PAGADA, factura.getEstado());

    }

    @Test (expected = ImporteInvalidoException.class)
    public void tetsCrearPagoMontoNegativoLanzaExcepcion(){
        Factura factura = new Factura(YearMonth.of(2026, 4), 10000.0);
        Pago pagarFactura = new Pago(LocalDateTime.now(), -200.0, factura);
    }

    @Test
    public void testPagoGetters() {
        Factura f = new Factura(YearMonth.of(2026, 5), 10000.0);
        Pago p = new Pago(LocalDateTime.now(), 10000.0, f);
        
        assertNotNull(p.getFechaPago());
        assertEquals(10000.0, p.getMonto(), 0.01);
        assertEquals(f, p.getFactura());
    }
}
