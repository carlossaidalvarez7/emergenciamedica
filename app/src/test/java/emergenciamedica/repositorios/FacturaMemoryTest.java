package emergenciamedica.repositorios;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

import emergenciamedica.facturacion.Factura;

public class FacturaMemoryTest{

    private FacturaRepositoryEnMemoria repositorio;
    private Factura factura1;
    private Factura factura2;

    @Before
    public void setUp(){

        repositorio = new FacturaRepositoryEnMemoria();
        factura1 = new Factura(YearMonth.of(2026 , 3) , 15000.0);
        factura2 = new Factura(YearMonth.of(2026 , 4) , 15000.0);

    }

    @Test
    public void agregar_facturaValida_seGuardaCorrectamente(){

        repositorio.agregar(factura1);

        assertEquals(1, repositorio.listar().size());
        assertTrue(repositorio.buscarPorPeriodo(YearMonth.of(2026 , 3)).isPresent());

    }

    @Test
    public void agregar_facturaNula_lanzaExcepcion(){

        assertThrows(IllegalArgumentException.class , () -> repositorio.agregar(null));

    }

    @Test
    public void agregar_facturaPeriodoDuplicado_lanzaExcepcion(){

        repositorio.agregar(factura1);
        Factura duplicada = new Factura(YearMonth.of(2026 , 3) , 20000.0);

        assertThrows(IllegalArgumentException.class , () -> repositorio.agregar(duplicada));

    }

    @Test
    public void buscarPorPeriodo_existente_retornaOptionalConFactura(){

        repositorio.agregar(factura1);

        Optional<Factura> resultado = repositorio.buscarPorPeriodo(YearMonth.of(2026 , 3));

        assertTrue(resultado.isPresent());
        assertEquals(15000.0 , resultado.get().getImporteTotal() , 0.001);

    }

    @Test
    public void listarPendientesYPagadas_filtraCorrectamente(){

        repositorio.agregar(factura1);
        repositorio.agregar(factura2);

        factura1.marcarComoPagada();        //      marcamos una factura como pagada

        List<Factura> pendientes = repositorio.listarPendientes();
        List<Factura> pagadas = repositorio.listarPagadas();

        assertEquals(1 , pendientes.size());
        assertEquals(YearMonth.of(2026, 4) , pendientes.get(0).getPeriodoMensual());

        assertEquals(1 , pagadas.size());
        assertEquals(YearMonth.of(2026, 3) , pagadas.get(0).getPeriodoMensual());

    }

}