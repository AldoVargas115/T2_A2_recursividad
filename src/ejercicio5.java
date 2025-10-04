/*
 * El caso base se presenta cuando el multiplicador es 0 (resultado 0) o cuando 
 * es 1 (resultado igual al multiplicando). En los demás casos, el programa suma el 
 * multiplicando al resultado de una nueva llamada con el multiplicador decrementado
 *  en una unidad. Aunque el codigo cumple con la multipkicacion lo hace de forma lineal, 
 * asi que su eficiencia se ve limitada
 */


public class ejercicio5{
    public int multiplicar(int multiplicando, int multiplicador){
        int res;
        if(multiplicador == 0){
            res = 0;
        }else{
            if(multiplicador == 1){
                res = multiplicando;
            }else{
                res = multiplicando + multiplicar(multiplicando,multiplicador-1);
            }
       }
       return res;
    }
}