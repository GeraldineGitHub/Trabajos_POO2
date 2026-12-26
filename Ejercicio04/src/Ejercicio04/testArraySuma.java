package Ejercicio04;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

public class testArraySuma {

    @Test
    public void testSumaPosicionesPares(){
        int[] dato = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        arraySuma arr = new arraySuma(dato);
        assertEquals(20, arr.sumaPosicionesPares());
    }
}
