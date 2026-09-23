package busquedas;

import java.util.List;
import java.util.stream.Collectors;

public class Ejer3 {

    public static void main(String[] args) {

        List<Integer> numeros = List.of(
                5,8,4,24,67,3,2,7,1,89
        );

        // Calcular la suma de los cuadrados de los numeros de la lista original
        int sumaCuadrados = numeros.stream()
                .mapToInt(num -> (int) Math.pow(num,2))
                .sum();

        System.out.println("Suma de todos los cuadrados de los numeros de la lista: "+sumaCuadrados);

    }

}
