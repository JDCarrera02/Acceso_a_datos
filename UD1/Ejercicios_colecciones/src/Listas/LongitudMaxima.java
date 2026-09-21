package Listas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class LongitudMaxima {
    public static void main(String[] args) {
        List<String>cadenas = new ArrayList<>(Arrays.asList(
           "Boton",
           "Hotel",
           "Celular",
           "Habitacion",
           "Contagio"
        ));

        int cadenaMaxima = longitudMaximaCadena(cadenas);
        System.out.println(cadenaMaxima);
    }

    static Integer longitudMaximaCadena(List<String>cadenas){
        if (!cadenas.isEmpty()){

            int longitudMaxima = cadenas.getFirst().length();

            for (String cadena:cadenas){
                if (cadena.length() > longitudMaxima){
                    longitudMaxima = cadena.length();
                }
            }

            return longitudMaxima;
        }

        return -1; // Si la lista está vacia, devuelve un numero negativo
    }
}
