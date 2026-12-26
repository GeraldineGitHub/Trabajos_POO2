package Ejercicio05;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class testMatrices {

    @Test
    public void testSumaMatrices(){
        int[][] matriz1 = {{1,2} , {6, 9}};
        int[][] matriz2 = {{8, 3} , {0, 1}};

        matrices mat = new matrices(matriz1, matriz2);
        int[][] resultado = mat.sumaMatrices();
        assertEquals(9, resultado[0][0]);
        assertEquals(10, resultado[1][1]);
        assertEquals(6, resultado[1][0]);
        assertEquals(5, resultado[0][1]);
    
    }
}
