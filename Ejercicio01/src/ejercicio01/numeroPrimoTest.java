package ejercicio01;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

public class numeroPrimoTest {

    @Test
    public void testNumeroPrimo(){
        numeroPrimo num = new numeroPrimo(5);
        assertTrue(num.esPrimo());
    }

    @Test
    public void testNumeroNoPrimo(){
        numeroPrimo num = new numeroPrimo(8);
        assertFalse(num.esPrimo());
    }
}
