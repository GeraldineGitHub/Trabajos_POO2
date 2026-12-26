package arregloEnteros;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

public class testArregloEnteros {
 @Test

 public void testEstaOrdeDec(){
    int [] datos = {9, 7, 5, 3, 1};
    arregloEnteros arr = new arregloEnteros(datos);
    assertTrue(arr.estaOrdDesc());
 }

 @Test

 public void testNoEstaOrdenDesc(){
    int[] datos = {3, 5, 6, 8, 9};
    arregloEnteros arr = new arregloEnteros(datos);
    assertFalse(arr.estaOrdDesc());
 }
}
