//1. Escribir un método que reciba un número n y devuelva true si n
//  es primo o false en caso contrario. 


package ejercicio01;

public class numeroPrimo {

    private int valor; 

    public numeroPrimo(int valor){
        this.valor = valor;
    }

    public boolean esPrimo(){
        if(valor <= 1)
            return false;
        for(int i = 2; i <= Math.sqrt(valor); i++){
            if(valor % i == 0) 
                return false;
        }
        return true;
    }
}
