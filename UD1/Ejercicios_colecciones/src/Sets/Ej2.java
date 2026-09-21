package Sets;

import java.util.*;

class Ej2 {
    public static void main(String[] args) {
        List<Integer>numeros = new ArrayList<>(Arrays.asList(
                5, 3, 3, 1, 9, 15, 5, 40, 8
        ));

        Set<Integer> noDuplicados = noDuplicados(numeros);

        noDuplicados.forEach(System.out::println);
    }

    static Set<Integer> noDuplicados(List<Integer>numeros){
        if (!numeros.isEmpty()){
            return new HashSet<>(numeros);
        }

        return new HashSet<>();
    }
}