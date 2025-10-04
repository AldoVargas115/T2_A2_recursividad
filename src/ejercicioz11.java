/*
 * El algoritmo para contar las ocurrencias de un carácter dentro de una cadena recorre
 * la cadena de manera recursiva, analizando cada posición una por una. El caso base ocurre 
 * cuando el índice llega al final de la cadena, momento en el que retorna 0. En cada paso,
 * compara el carácter actual con el buscado y, si coinciden, suma 1 al resultado de la llamada
 * recursiva que avanza a la siguiente posición.
 * El codigo cumple con la recursividad pero su eficiencia se ve reducida por la causa de que
 * el programa recorre toda la cadena sin atajos.
 */
public class ejercicioz11{
    public int contarOcurrencias(char buscado, String cad){
        int pos = 0;
        return contarOcurrencias(buscado,cad,pos);
    }
    private int contarOcurrencias(char buscado, String cad, int pos){
        int res;
        if(pos == cad.length()){
            res = 0;
        }else{
            char actual = cad.charAt(pos);
            int aux = 0;
            if(actual == buscado){
                aux = 1;
            }
            res = aux+contarOcurrencias(buscado,cad,pos+1);
        }
        return res;
    }
}
