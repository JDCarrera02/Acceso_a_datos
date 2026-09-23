package ejercicios_basicos;

import java.util.List;
import java.util.function.Predicate;

public class Ejer1 {
    public static void main(String[] args) {

        List<Integer> numeros = List.of(
                5,8,4,24,67,3,2,7,1,89
        );

        // Creacion del Predicate
        Predicate<Integer> eliminarImpares = num -> num%2==0;

        // Filtrado de informacion
        List<Integer> numsPares = numeros.stream()
                .filter(eliminarImpares)
                .toList();

        // Mostrar resultados
        System.out.println(numsPares);

    }
}
