package busquedas;

import busquedas.Modelos.Fruta;

import java.util.List;

public class Ejer2 {
    public static void main(String[] args) {

        List<Fruta> fruteria = List.of(
                new Fruta("sandia", "verde"),
                new Fruta("piña", "amarillo"),
                new Fruta("durazno", "anaranjado"),
                new Fruta("kiwi", "verde"),
                new Fruta("manzana", "rojo")
        );

        List<String> colores = fruteria.stream()
                        .map(Fruta::getColor)
                        .distinct()
                        .toList();

        for (String color: colores){
            System.out.print(color+" | ");
        }
    }
}
