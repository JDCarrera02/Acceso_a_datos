package busquedas;

import busquedas.Modelos.Empleado;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Ejer5 {
    public static void main(String[] args) {

        // Lista de empleados
        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Gabriela", "Informatica"));
        empleados.add(new Empleado("Fabian", "Finanzas"));
        empleados.add(new Empleado("Laura", "Informatica"));
        empleados.add(new Empleado("Pedro", "RRHH"));
        empleados.add(new Empleado("Felipe", "Informatica"));
        empleados.add(new Empleado("Diego", "Finanzas"));

        // Agrupar lista por departamento
        Map<String, List<Empleado>> agrupacionPorDepartamento = empleados.stream()
                .collect(Collectors.groupingBy(Empleado::getDepartamento));
        // Mostrar resultados
        agrupacionPorDepartamento.forEach((dep, listaEmpleados) ->
                System.out.println(dep + ": " + listaEmpleados));

        // Contar cuantos empleados hay en cada departamento
        /*
        Opcion 1:
        for (Map.Entry<String, List<Empleado>> entry: agrupacionPorDepartamento.entrySet()){
            // Para mostrar cuantos hay en cada departamento
            long cantidadDep = entry.getValue().size();

            // Imprimir
            System.out.println("Departamento: "+entry.getKey()+" N°empleados: "+cantidadDep);
        }*/

        // Opcion 2
        // Contar empleados por departamento
        Map<String, Long> conteoPorDepartamento = empleados.stream()
                .collect(Collectors.groupingBy(Empleado::getDepartamento, Collectors.counting()));

        System.out.println("Número de empleados por departamento:");
        conteoPorDepartamento.forEach((dep, cantidad) ->
                System.out.println(dep + ": " + cantidad));

        // Dado un departamento mostrar empleados:
        /*
        Opcion 1

        String departamentoBuscado = "Informatica";

        List<Empleado> empleadosDelDep = agrupacionPorDepartamento
                .getOrDefault(departamentoBuscado, new ArrayList<>());

        System.out.println("\nEmpleados de " + departamentoBuscado + ": " + empleadosDelDep);
         */

        // Opcion 2
        String departamentoBuscado = "Informatica";

        System.out.println(" Empleados de " + departamentoBuscado + ":");
        empleados.stream()
                .filter(e -> e.getDepartamento().equalsIgnoreCase(departamentoBuscado))
                .forEach(System.out::println);

        // Dado un nombre, mostrar departamento
        String nombreBuscado = "Pedro";
        
        String departamento = empleados.stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombreBuscado))
                .map(Empleado::getDepartamento)
                .findFirst()
                .orElse("Empleado no encontrado");

        System.out.println("\n" + nombreBuscado + ": " + departamento);
    }
}
