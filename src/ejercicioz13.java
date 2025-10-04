/*
 * El algoritmo para verificar si una palabra o frase es un palíndromo primero normaliza 
 * la cadena, eliminando espacios y comas y convirtiendo todos los caracteres a minúsculas.
 * Después, utiliza un proceso recursivo con dos índices, uno que avanza desde la izquierda
 * y otro que retrocede desde la derecha, comparando los caracteres correspondientes en cada paso.
 * Este codigo cumple con la recursividad y con la eficiencia suficiente, ya que se podria ver 
 * limitado por el tamanio de la o las palabras ingresadas.
 */



public class ejercicioz13{
    public String verificarCadena(String cad){
        cad = normalizarCadena(cad);
        int izq = 0;
        int der = cad.length()-1;
        return verificarCadena(cad,izq,der);
    }
    
    private String verificarCadena(String cad, int izq, int der){
        String res;
        if(der<izq){
            res = "Es Palindromo";
        }else{
            char actIzq = cad.charAt(izq);
            char actDer = cad.charAt(der);
            if(actIzq != actDer){
                res = "NO es Palindromo";
            }else{
                res = verificarCadena(cad, izq+1, der-1);
            }
        }
        return res;
    }
    
    private String normalizarCadena(String cad){
        String res = "";
        for(int pos=0; pos<cad.length(); pos++){
            char actual = cad.charAt(pos);
            if(actual != ' ' && actual != ','){
                res = res+actual;
            }
        }
        return res.toLowerCase();
    }
}
