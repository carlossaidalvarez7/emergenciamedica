package emergenciamedica.facturacion;

import java.time.YearMonth;
import static org.junit.Assert.*;
import org.junit.Test;
import emergenciamedica.exceptions.DatoObligatorioFaltanteException;
import emergenciamedica.exceptions.ImporteInvalidoException;

public class FacturaTest{
    
    @Test 
    public void testCrearFacturaEnEstadoInicialPendiente(){

        Factura factura = new Factura(YearMonth.of(2026, 4), 12000.0);
        assertEquals(EstadoFactura.PENDIENTE, factura.getEstado());
    
    }


    @Test 
    public void testCrearFacturaYMarcaComoPagada(){

        Factura factura = new Factura(YearMonth.of(2026, 4), 12000.0);

        factura.marcarComoPagada();

        assertEquals(EstadoFactura.PAGADA, factura.getEstado());

    }

    @Test (expected = ImporteInvalidoException.class)
    public void testCrearFacturaConImporteInvalidaLanzarExcepcion(){

        Factura factura = new Factura(YearMonth.of(2026, 4), -500.0);

    }

    @Test 
    public void testFacturaEquals(){

        Factura factura1 = new Factura(YearMonth.of(2026, 4), 2000.0);
        Factura factura2 = new Factura(YearMonth.of(2026, 4), 2000.0);

        assertTrue(factura1.equals(factura2));

    }

    @Test(expected = DatoObligatorioFaltanteException.class)
    public void testCrearFacturaPeriodoNullLanzaExcepcion(){

        Factura factura1 = new Factura(null, 1000.0);

    }

    @Test
    public void testFacturaSettersYGettersRestantes(){

        Factura f = new Factura(YearMonth.of(2026, 1), 5000.0);
        f.setImporteTotal(8000.0);
        f.setPeriodoMensual(YearMonth.of(2026, 2));
        f.setEstado(EstadoFactura.PAGADA);

        assertEquals(8000.0, f.getImporteTotal(), 0.01);
        assertEquals(YearMonth.of(2026, 2), f.getPeriodoMensual());
        assertEquals(EstadoFactura.PAGADA, f.getEstado());
    
    }

}