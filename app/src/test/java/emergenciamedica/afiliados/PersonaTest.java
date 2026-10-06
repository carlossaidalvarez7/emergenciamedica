package emergenciamedica.afiliados;

import org.junit.Test;

import emergenciamedica.Exceptions.DatoObligatorioFaltanteException;

public class PersonaTest {
    

   @Test(expected = IllegalArgumentException.class)
    public void testCrearPersonaConApellidoVacioLanzaExcepcion() {
        
        AfiliadoTitular afiliadoSinApellido = new AfiliadoTitular("", "Mikeas", "12345678", "25", 10000.0, 5000.0);
        
    }

    @Test (expected = DatoObligatorioFaltanteException.class)
    public void testCrearPersonaConDniIncorrectoLanzaExcepcion(){

        AfiliadoTitular afiliadoDniIncorrecto = new AfiliadoTitular("Suarez", "Ramon", "345665789", "21", 10000.0, 40000.0);

    }

    @Test(expected = IllegalArgumentException.class)
    public void testCrearPersonaConNombreVacioLanzaExcepcion() {
        
        AfiliadoTitular afiliadoSinNombre = new AfiliadoTitular("", "", "12345678", "25", 10000.0, 5000.0);
        
    }


}