package ejercicios_basicos;

import java.util.List;
import java.util.function.Predicate;

public class Ejer5 {
    public static void main(String[] args) {

        // Lista de nombres
        List<String> nombres = List.of(
                "Pepe", "alejandro", "Gonzalo", "Laura", "ana", "Victor", "Andrea", "Maria", "Juan"
        );

        // Creacion del Predicate
        Predicate<String> nombresPorA = nombre -> nombre.toLowerCase().startsWith("a");

        // Filtrado de datos
        nombres.stream().filter(nombresPorA).forEach(System.out::println);

    }
}
