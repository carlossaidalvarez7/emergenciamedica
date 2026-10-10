package emergenciamedica.afiliados;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.security.PublicKey;

import org.junit.Test;

import emergenciamedica.exceptions.DatoObligatorioFaltanteException;

public class PersonaTest {
    

    @Test(expected = DatoObligatorioFaltanteException.class)
    public void testCrearPersonaConApellidoVacioLanzaExcepcion() {
        AfiliadoTitular afiliadoSinApellido = new AfiliadoTitular("", "Mikeas", "12345678", "25", 10000.0, 5000.0);
    }

    @Test (expected = DatoObligatorioFaltanteException.class)
    public void testCrearPersonaConDniIncorrectoLanzaExcepcion(){
        AfiliadoTitular afiliadoDniIncorrecto = new AfiliadoTitular("Suarez", "Ramon", "345665789", "21", 10000.0, 40000.0);
    }

    @Test(expected = DatoObligatorioFaltanteException.class)
    public void testCrearPersonaConNombreVacioLanzaExcepcion() {
        AfiliadoTitular afiliadoSinNombre = new AfiliadoTitular("", "", "12345678", "25", 10000.0, 5000.0);
    }


    @Test 
    public void testPersonaDniValidoyEquals(){
        IntegranteFamiliar integrante1 = new IntegranteFamiliar("Suarez", "Alejo", "33456678", "Primo");
        IntegranteFamiliar integrante2 = new IntegranteFamiliar("Lopez", "Joaquin", "33456678", "Primo");
    
        assertEquals("Suarez", integrante1.getApellido());
        assertEquals("Joaquin", integrante2.getNombre());
        assertTrue(integrante1.equals(integrante2));
    }


    @Test (expected = DatoObligatorioFaltanteException.class)
    public void testPersonaDniInvalidoLanzarExcepcion(){
        IntegranteFamiliar integranteFamiliar3  = new IntegranteFamiliar("Lopez", "Joaquin", "3345667823434", "Primo");
    }

    @Test (expected = DatoObligatorioFaltanteException.class)
    public void testPersonaApellidoInvalidoLanzarExcepcion(){
        IntegranteFamiliar integrante4 = new IntegranteFamiliar("", "Joaquin", "33456678", "Primo");
    }

    @Test
    public void testPersonaEqualsCasosBordeYHashCode() {
        IntegranteFamiliar p = new IntegranteFamiliar("Gomez", "Juan", "12345678", "Hijo");
        assertFalse(p.equals(null));
        assertFalse(p.equals("unTextoCualquiera"));
        assertTrue(p.equals(p));
        assertNotNull(p.hashCode());
    }

}