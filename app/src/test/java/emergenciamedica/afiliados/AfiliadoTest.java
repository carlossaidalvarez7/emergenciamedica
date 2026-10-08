package emergenciamedica.afiliados;

import org.junit.Test;

import emergenciamedica.Exceptions.ImporteInvalidoException;
import emergenciamedica.afiliados.AfiliadoTitular;
import emergenciamedica.facturacion.EstadoFactura;
import emergenciamedica.facturacion.Factura;

import java.time.YearMonth;

import org.junit.Assert;

public class AfiliadoTest {
    

    @Test 
    public void TestAgregarFamiliarSumaUnElementoALaLista(){

        AfiliadoTitular afiliado1 = new AfiliadoTitular("Brizuela", "Marcos", "12456476", "10", 20000.0, 40000.0);
        IntegranteFamiliar integrante1 = new IntegranteFamiliar("Morales", "Oscar", "15568789", "Padre");


        afiliado1.agregarFamiliar(integrante1);

        Assert.assertEquals(1, afiliado1.getGrupoFamiliar().size() );
    }

    @Test 
    public void TestAgregarFacturaSumaUnElementoALaLista(){

        AfiliadoTitular afiliado2 = new AfiliadoTitular("Brizuela", "Marcos", "12456476", "9", 20000.0, 40000.0);

        Factura factura1 = new Factura(YearMonth.now(), 15000.0, EstadoFactura.PENDIENTE);

        afiliado2.agregarFactura(factura1);

        Assert.assertEquals(1, afiliado2.getHistorialFacturas().size());

    }

    @Test (expected = ImporteInvalidoException.class) // expected ees una instruccionde JUnit para decirle 
                                                      // que el objito de esta prueba es que salte ese esa excepcion
    public void TestComprabarExcepcionTarifaNegativa(){
        AfiliadoTitular afiliado3 = new AfiliadoTitular("Silva", "Jorge", "12345678", "11", -100.0, 40000.0);

    }


   
}
