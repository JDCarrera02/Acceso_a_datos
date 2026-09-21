package Sets;

import java.util.*;
import java.util.stream.Collectors;

public class Ej3 {
    public static void main(String[] args) {

        List<String>cadenas = new ArrayList<>(Arrays.asList(
                "Caballo", "ejemplo", "Goma", "caballo", "ejemplo", "hola"
        ));

        System.out.println(cadenasUnicas(cadenas));
    }

    static LinkedHashSet<String> cadenasUnicas(List<String>cadenas){
        if (!cadenas.isEmpty()){
            return cadenas.stream()
                    .map(String::toLowerCase)
                    .collect(Collectors.toCollection(LinkedHashSet::new));
        }
        return new LinkedHashSet<>(); // Devolver HashSet vacio
    }
}