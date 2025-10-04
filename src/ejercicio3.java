/*
 * El codigo aplica la recursividad funciona de forma en que si el valor de 
 * n es 0 o 1, se devuelve ese mismo valor como caso base y para valores 
 * mayores, la función invoca recursivamente a fibo(n-1) y fibo(n-2) y suma los resultados.
 * El unico inconveniente de este proceso es que se repiten muchas veces algunas ooeraciones.
 */
public class ejercicio3{
    public int fibo(int n){
        int res;
        if(n==0){
            res = 0;
        }else{
            if(n==1){
                res = 1;
            }else{
                res = fibo(n-1)+fibo(n-2);
            }
        }
        return res;
    }
    
    public int fibo2(int n){
        if(n==0){
            return 0;
        }else{
            if(n==1){
                return 1;
            }else{
                return fibo2(n-1)+fibo2(n-2);
            }
        }
    }
}
