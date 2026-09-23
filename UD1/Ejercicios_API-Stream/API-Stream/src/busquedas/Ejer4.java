package busquedas;

import busquedas.Modelos.Persona;
import busquedas.Modelos.ordenarPorEdad;
import busquedas.Modelos.ordenarPorNombre;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Ejer4 {

    public static void main(String[] args) {

        List<Persona> personas = new ArrayList<>();

        personas.add(new Persona("Ignacio", 45));
        personas.add(new Persona("Felipe", 20));
        personas.add(new Persona("Santiago", 19));
        personas.add(new Persona("Fabian", 32));
        personas.add(new Persona("Fernando", 60));

        // Ordenar lista
        personas.sort(new ordenarPorEdad());

        // Mostrar resultados
        for (Persona persona: personas){
            System.out.println(persona+" | ");
        }

        // Ordenar por nombre de forma ascendente
        personas.sort(new ordenarPorNombre());
        System.out.println("--".repeat(10));

        for (Persona per: personas){
            System.out.println(per+" | ");
        }

    }

}
