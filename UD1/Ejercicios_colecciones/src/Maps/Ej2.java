package Maps;

import java.util.*;

class Ej2 {
    public static void main(String[] args) {

        List<String>cadenas = new ArrayList<>(List.of(
                "caballo", "nombre", "comida", "caballo", "manzana", "nombre", "hotel", "ola"
        ));

        System.out.println(unicosApariciones(cadenas));

    }

    static LinkedHashMap<String,Integer> unicosApariciones(List<String>cadenas){
        if (!cadenas.isEmpty()) {
            LinkedHashMap<String,Integer> cadenasUnicas = new LinkedHashMap<>();

            for (String cadena: cadenas){
                cadenasUnicas.put(cadena, cadenasUnicas.getOrDefault(cadena,0)+1);
            }

            return cadenasUnicas;
        }

        return new LinkedHashMap<>();
    }
}
