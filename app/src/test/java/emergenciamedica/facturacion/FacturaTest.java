package emergenciamedica.facturacion;

import java.time.YearMonth;
import static org.junit.Assert.*;
import org.junit.Test;

import emergenciamedica.exceptions.ImporteInvalidoException;

public class FacturaTest {
    
    @Test 
    public void testCrearFacturaEnEstadoInicialPendiente(){
        Factura factura = new Factura(YearMonth.of(2026, 4), 12000.0);
        assertEquals(EstadoFactura.PENDIENTE, factura.getEstado());
    
    }


    @Test 
    public void testCrearFacturaYMarcaComoPagada(){
        Factura factura = new Factura(YearMonth.of(2026, 4), 12000.0);

        factura.mercarComoPagada();

        assertEquals(EstadoFactura.PAGADA, factura.getEstado());
    }

    @Test (expected = ImporteInvalidoException.class)
    public void testCrearFacturaConImporteInvalidaLanzarExcepcion(){
        Factura factura = new Factura(YearMonth.of(2026, 4), -500.0);


    }
}
