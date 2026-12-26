// 6. Escribir un método que reciba dos arreglos a1 y a2, de 
// enteros ordenados de mayor a menor e intercale los elementos
//  de los arreglos que recibe en un nuevo arreglo, tal que el 
// arreglo resultante también esté ordenado. Por ejemplo: 
// a1 = [-5, 0, 0, 1, 5] a2 = [-10, 0, 7] 
// resultado = [-10, -5, 0, 0, 0, 1, 5, 7]

package ejercicio06;

public class Intercalador {

     private int[] a1;
    private int[] a2;

    public Intercalador(int[] a1, int[]a2){
        this.a1 = a1;
        this.a2 = a2;
    }

    public int[] intercalar(){
        if(!estaOrdenadoDesc(a1) || !estaOrdenadoDesc(a2)){
            throw new Error("Los numeros deben estar ordenados de mayor a menor en ambas listas");
        }

        int[] resultado = new int[a1.length + a2.length];
        int i = 0; // indice para a1
        int j = 0; // indice para a2
        int k = 0; //indice para resultado

        while(i < a1.length && j < a2.length){
            if(a1[i] < a2[j]){
              resultado[k] = a1[i];
              i++; 
            }
            else {resultado[k] = a2[j];
            j++;
            }
            k++;
        }

        while(i < a1.length){
            resultado[k] = a1[i];
            i++;
            k++;
        }

        while(j < a2.length){
            resultado[k] =a2[j];
            j++;
            k++;
        }
         return resultado;
    }

    private boolean estaOrdenadoDesc(int[] arr){
        for(int i = 0; i < arr.length - 1; i++){
            if(arr[i] < arr[i + 1]){
                return false;
            }
        }
        return true;
    }
}
