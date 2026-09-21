package Sets;

import java.util.HashSet;
import java.util.Set;

class Ej1 {
    public static void main(String[] args) {
        Set<String>cadenas = new HashSet<>();

        cadenas.add("Gira");
        cadenas.add("Conocer");
        cadenas.add("Jugar");
        cadenas.add("Animo");
        cadenas.add("@");
        cadenas.add("Derrota");

        cadenas.forEach(System.out::println);

        // No sigue un orden logico, como lo seria por la naturaleza del tipo de dato
        // Simplemente utiliza internamente hashcode() e equals() para definir si un elemento esta duplicado o no
    }
}
