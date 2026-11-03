package emergenciamedica.repositorios;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

import emergenciamedica.afiliados.AfiliadoTitular;
import emergenciamedica.facturacion.Factura;

public class AfiliadoMemoryTest{

    private AfiliadoRepositoryEnMemoria repositorio;
    private AfiliadoTitular afiliado1;
    private AfiliadoTitular afiliado2;

    @Before
    public void setUp(){

        repositorio = new AfiliadoRepositoryEnMemoria();
        afiliado1 = new AfiliadoTitular("Gomez" , "Juan" , "12345678" , "AF-001" , 10000.0 , 2000.0);
        afiliado2 = new AfiliadoTitular("Perez" , "Maria" , "87654321" , "AF-002" , 12000.0 , 2500.0);
    
    }

    @Test
    public void agregar_afiliadoValido_seGuardaCorrectamente(){

        repositorio.agregar(afiliado1);

        assertEquals(1 , repositorio.listar().size());
        assertTrue(repositorio.buscarPorDni("12345678").isPresent());

    }

    @Test
    public void agregar_afiliadoNulo_lanzaExcepcion(){

        assertThrows(IllegalArgumentException.class , () -> repositorio.agregar(null));

    }

    @Test
    public void agregar_afiliadoConDniExistente_lanzaExcepcion(){

        repositorio.agregar(afiliado1);
        
        AfiliadoTitular duplicado = new AfiliadoTitular("Gomez" , "Pedro" , "12345678" , "AF-003" , 10000.0 , 2000.0);

        assertThrows(IllegalArgumentException.class , () -> repositorio.agregar(duplicado));

    }

    @Test
    public void buscarPorDni_existente_retornaOptionalConAfiliado(){

        repositorio.agregar(afiliado1);

        Optional<AfiliadoTitular> resultado = repositorio.buscarPorDni("12345678");

        assertTrue(resultado.isPresent());
        assertEquals("Gomez", resultado.get().getApellido());

    }

    @Test
    public void buscarPorDni_inexistente_retornaOptionalVacio(){

        Optional<AfiliadoTitular> resultado = repositorio.buscarPorDni("99999999");

        assertTrue(resultado.isEmpty());

    }

    @Test
    public void eliminar_afiliadoExistente_retornaTrueYLoElimina(){

        repositorio.agregar(afiliado1);

        boolean eliminado = repositorio.eliminar("12345678");

        assertTrue(eliminado);
        assertTrue(repositorio.buscarPorDni("12345678").isEmpty());
        
    }

    @Test
    public void eliminar_afiliadoInexistente_retornaFalse(){

        boolean eliminado = repositorio.eliminar("99999999");

        assertFalse(eliminado);

    }

    @Test
    public void listarEnMora_retornaAfiliadosConMasDeDosFacturasImpagas(){

        //      afiliado 1 tiene 3 facturas pendientes (Mora)
        afiliado1.agregarFactura(new Factura(YearMonth.of(2026, 1) , 10000.0));
        afiliado1.agregarFactura(new Factura(YearMonth.of(2026, 2) , 10000.0));
        afiliado1.agregarFactura(new Factura(YearMonth.of(2026, 3) , 10000.0));

        //      afiliado 2 sin facturas impagas
        repositorio.agregar(afiliado1);
        repositorio.agregar(afiliado2);

        List<AfiliadoTitular> morosos = repositorio.listarEnMora();

        assertEquals(1, morosos.size());
        assertEquals("12345678", morosos.get(0).getDni());

    }

}