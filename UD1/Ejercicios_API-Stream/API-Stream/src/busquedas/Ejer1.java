package busquedas;

import busquedas.Modelos.Fruta;

import java.util.List;

public class Ejer1 {

    public static void main(String[] args) {

        // Crear lista con frutas
        List<Fruta>fruteria = List.of(
                new Fruta("sandia", "verde"),
                new Fruta("piña", "amarillo"),
                new Fruta("durazno", "anaranjado"),
                new Fruta("kiwi", "marron"),
                new Fruta("manzana", "rojo")
        );

        // Obtener lista
        List<String> nombresFrutas = fruteria.stream()
                .map(Fruta::getNombre)
                .toList();

        // Mostrar resultados
        for (String nombre: nombresFrutas){
            System.out.print(nombre+" | ");
        }
    }
}
