// 5. Escribir un método que reciba dos matrices de NxN y 
// devuelva la suma de las mismas. Podemos considerar que las
//  matrices se representan como un arreglo bidimensional. 

package Ejercicio05;

public class matrices {

    private int [][] matriz1;
    private int [][] matriz2;

    public matrices(int [][] matriz1 , int [][] matriz2){
        this.matriz1 = matriz1;
        this.matriz2 = matriz2;
    }

    public int[][] sumaMatrices(){
        int n = matriz1.length;
        int[][] resultado = new int[n][n];


        for(int i = 0; i < n; i++){
            for(int j = 0; j < n ; j++){
                resultado [i][j] = matriz1[i][j] + matriz2[i][j];
            }
        }
        return resultado;
    }
}
        
 
