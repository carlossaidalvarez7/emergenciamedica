package emergenciamedica.repositorios;

import java.time.LocalDateTime;
import java.time.YearMonth;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import org.junit.Before;
import org.junit.Test;

import emergenciamedica.facturacion.EstadoFactura;
import emergenciamedica.facturacion.Factura;
import emergenciamedica.facturacion.Pago;

public class PagoMemoryTest{

    private PagoRepositoryEnMemoria repositorio;
    private Factura factura;

    @Before
    public void setUp(){

        repositorio = new PagoRepositoryEnMemoria();
        factura = new Factura(YearMonth.of(2026 , 4) , 15000.0);

    }

    @Test
    public void registrarPago_pagoValido_seGuardaYActualizaEstadoFactura(){

        Pago pago = new Pago(LocalDateTime.now() , 15000.0 , factura);

        repositorio.registrarPago(pago);

        assertEquals(1 , repositorio.listar().size());
        assertEquals(EstadoFactura.PAGADA , factura.getEstado());

    }

    @Test
    public void registrarPago_pagoNulo_lanzaExcepcion(){

        assertThrows(IllegalArgumentException.class , () -> repositorio.registrarPago(null));

    }
    
}