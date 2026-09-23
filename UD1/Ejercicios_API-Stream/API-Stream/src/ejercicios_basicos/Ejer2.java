package ejercicios_basicos;

import java.util.List;
import java.util.function.Consumer;

public class Ejer2 {
    public static void main(String[] args) {

        // Crear lista de cadenas
        List<String> cadenas = List.of(
                "Hola", "Gorro", "banana", "limon", "Toro"
        );

        // Consumer
        Consumer<String> imprimirCadenas = System.out::println;

        // Impresion de la lista
        cadenas.forEach(imprimirCadenas);
    }
}
