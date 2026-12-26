// 3. Escribir un método que reciba un arreglo de enteros y 
// devuelva true si el arreglo está ordenado de mayor a menor
//  y false si está desordenado.

package arregloEnteros;

public class arregloEnteros {

    private int [] datos;

    public arregloEnteros(int [] datos){
        this.datos = datos;
    }

    public boolean estaOrdDesc(){
        for(int i = 0; i < datos.length -1; i++){
            if(datos [i] > datos [i+1])
                return true;
        }

        return false; 
    }
}
