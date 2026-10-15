package emergenciamedica.afiliados;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class IntegranteFamiliarTest{

    @Test 
    public void testIntegranteFamiliarGettersYSetters(){
        
        IntegranteFamiliar familiar = new IntegranteFamiliar("Alvarez", "Carlos", "12345678", "Hijo");
        assertEquals("Hijo", familiar.getParentesco());
        familiar.setParentesco("Hermano");
        assertEquals("Hermano", familiar.getParentesco());

    }

}