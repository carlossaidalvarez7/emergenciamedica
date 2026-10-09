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
}
