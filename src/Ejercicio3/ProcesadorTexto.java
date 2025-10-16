package Ejercicio3;

public class ProcesadorTexto {

    public int getLongitud(String texto){
        if(texto == null){
            throw new IllegalArgumentException("El texto no puede ser nulo");
        }
        return texto.length();
    }
}
