package ejer1;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ParticionNumeros {
    public static void main(String[] args) {

        List<Integer> listaNumeros = new LinkedList<>();

        // Generar lista
        for (int i = 1; i<11;i++){
            listaNumeros.add(i);
        }

        // Particionar lista
        Map<Boolean, List<Integer>>particion = listaNumeros.stream()
                .collect(Collectors.partitioningBy(num -> num%2==0));

        System.out.println(particion);
    }
}
