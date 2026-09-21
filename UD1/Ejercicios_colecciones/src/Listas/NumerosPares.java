package Listas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class NumerosPares {
    public static void main(String[] args) {
        List<Integer>listaEnteros = new ArrayList<>(Arrays.asList(
                3,
                4,
                8,
                9,
                2,
                1
        ));

        List<Integer>pares = devolverPares(listaEnteros);

        pares.forEach(System.out::println);
    }

    static List<Integer> devolverPares(List<Integer>lista){
        if (!lista.isEmpty()){
            return lista.stream().filter(integer -> integer%2==0).toList();
        }

        return lista;
    }
}
