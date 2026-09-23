package ejercicios_basicos;

import java.util.List;
import java.util.function.Function;

public class Ejer3 {
    public static void main(String[] args) {

        List<Integer> nums = List.of(
                5, 8, 25, 10, 44, 89, 77, 61
        );

        // Creacion de Function
        Function<Integer, Integer> cubo = num -> (int) Math.pow(num,3);

        // Stream
        List<Integer> cuboNumeros = nums.stream()
                .map(cubo)
                .toList();

        System.out.println(cuboNumeros);
    }
}
