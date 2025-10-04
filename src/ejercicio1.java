/*
 * El codigo sirve para contar los digitos de un numero. Para esto va dividiendo las cifras entre 10 para
 * ir reduciendo la cifra final. Al final, este algoritmo funciona de forma eficiente por la velocidad y
 * la forma en la que simplifica la cifra. La division funciona de forma en que, al dividir entre 10, se 
 * elimina la ultima cifra del numero y el proceso continua hasta que el numero sea menor a 10.
 */
public class ejercicio1{
    public int contarDigitos(int numero){
        int res;
        if(numero<10){
            res = 1;
        }else{
            numero = numero/10;
            res = 1+ contarDigitos(numero);
        }
        return res;
    }
    
    public int contarDigitos2(int numero){
        if(numero<10){
            return 1;
        }else{
            numero = numero/10;
            return 1+ contarDigitos2(numero);
        }
    }
}
