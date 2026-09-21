package Listas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class ListsStrings {
    public static void main(String[] args) {

        List<String> lista = new ArrayList<>(Arrays.asList(
                "Pepe",
                "Juan",
                "Ana",
                "Carlos"
        ));

        // Imprimir elementos
        lista.forEach(System.out::println);
    }
}
