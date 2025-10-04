/*
 * El algoritmo para transformar un número decimal en su equivalente binario utiliza recursión.
 *  En cada paso se obtiene el residuo de dividir el número entre 2, que corresponde al siguiente
 *  dígito en la representación binaria. Luego, el número se divide entre 2 y se continúa el proceso,
 *  incrementando el exponente que indica la posición del bit. El caso base se alcanza cuando el 
 *  número se reduce a 0.
 *  Este algoritmo cumple con la eficiencia necesaria y con la recursividad, ya que el codigo reduce
 *  rapidamente el problema haciendo  divisiones sucesivas y ya solo depende de la cantidad de digitos 
 *  necesarios para represenntar el resultado en binario.
 */





public class ejercicio9{
    public int transformar(int numero){
        int base = 10;
        int exp = 0;
        return transformar(numero,base,exp);
    }
    
    private int transformar(int numero, int base, int exp){
        int res;
        if(numero == 0){
            res = 0;
        }else{
            int residuo = numero%2;
            numero = numero/2;
            res = (residuo*(int)(Math.pow(base,exp))+transformar(numero,base,exp+1));
        }
        return res;
    }
    
    private int transformar2(int numero, int base, int exp){
        if(numero == 0){
            return 0;
        }else{
            int residuo = numero%2;
            numero = numero/2;
            return (residuo*(int)(Math.pow(base,exp))+transformar2(numero,base,exp+1));
        }
    }
}
