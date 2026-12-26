//4. Escribir un método que reciba un arreglo de enteros y 
// devuelva la suma de los elementos que se encuentran en 
// posiciones pares (incluido el elemento de la posición 0). 
// Por ejemplo: Dado el arreglo [1, 2, 13 ,4, 8, 6] devuelve 22
//  (1+13+8). 

package Ejercicio04;

public class arraySuma {

    private int[] dato;

    public arraySuma(int[] dato){
        this.dato = dato;
    }

    public int sumaPosicionesPares(){
        int suma = 0;
        for(int i = 0; i < dato.length ; i+=2){
            suma += dato[i];
        }
        return suma;
    }
}
