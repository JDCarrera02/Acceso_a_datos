package ejercicios_basicos;

import java.util.List;

public class Ejer6 {
    public static void main(String[] args) {

        // Creacion de la lista
        List<Integer> nums = List.of(
                5, 8, 25, 10, 44, 89, 77, 61
        );

        // Realizar operacion "Con Consumer"
        nums.stream().forEach(num -> System.out.println(num*2));
    }
}
