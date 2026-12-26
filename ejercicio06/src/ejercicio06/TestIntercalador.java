package ejercicio06;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class TestIntercalador {

   @Test
   public void testIntercalar(){
    int[] a1 = {6, 4, 2, 0, -5};
    int[] a2 = {9, 8, 7, 3, 1};
    Intercalador in = new Intercalador(a1, a2);
    int[] resultado = in.intercalar();

    assertEquals(6, resultado[0]);
    assertEquals(4, resultado[1]);
    assertEquals(2, resultado[2]);
    assertEquals(0, resultado[3]);
    assertEquals(-5, resultado[4]);
    assertEquals(9, resultado[5]);
    assertEquals(8, resultado[6]);
    assertEquals(7, resultado[7]);
    assertEquals(3, resultado[8]);
    assertEquals(1, resultado[9]);
   }
}
