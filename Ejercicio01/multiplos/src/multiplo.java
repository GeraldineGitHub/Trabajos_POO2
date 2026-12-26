public class multiplo {

    private int limite; 

    public multiplo (int limite){
        this.limite = limite;
    }

    public int sumaMultiplo(){
        int suma = 0; 
        for(int i = 0; i < limite; i++){
            if(i % 3 == 0 || i % 5 == 0){
                suma += i;
            }
        }
        return suma;
    }
}
