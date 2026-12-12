package ejer2;

import ejer2.modelo.Empleado;

import java.util.*;
import java.util.stream.Collectors;

public class MainEjer2 {

    public static void main(String[] args) {
        List<Empleado> employees = Arrays.asList(
                new Empleado("Alice", new ArrayList<>(Arrays.asList("Project1", "Project2")), new ArrayList<>(Arrays.asList("Java", "Spring")), 35, 60000),
                new Empleado("Bob", new ArrayList<>(Arrays.asList("Project3")), new ArrayList<>(Arrays.asList("JavaScript", "React")), 28, 45000),
                new Empleado("Charlie", new ArrayList<>(Arrays.asList("Project1", "Project4")), new ArrayList<>(Arrays.asList("Java", "Angular")), 40, 70000),
                new Empleado("David", new ArrayList<>(Arrays.asList("Project2", "Project3", "Project5")), new ArrayList<>(Arrays.asList("Python", "Django")), 32, 80000),
                new Empleado("Eve", new ArrayList<>(Arrays.asList("Project5")), new ArrayList<>(Arrays.asList("Java", "Spring", "Hibernate")), 25, 50000),
                new Empleado("Frank", new ArrayList<>(Arrays.asList("Project1", "Project3")), new ArrayList<>(Arrays.asList("Java", "Spring")), 35, 90000),
                new Empleado("Grace", new ArrayList<>(Arrays.asList("Project2", "Project4")), new ArrayList<>(Arrays.asList("Java", "Spring")), 35, 80000),
                new Empleado("Heidi", new ArrayList<>(Arrays.asList("Project1", "Project3")), new ArrayList<>(Arrays.asList("Java", "Spring")), 35, 38000)
        );

        // Mostrar los empleados mayores de 30 años con un salario superior a 50000
        employees.stream()
                .filter(empleado -> empleado.getEdad() > 30)
                .filter(empleado -> empleado.getSalario() > 50000)
                .forEach(System.out::println);

        // Muestra los empleados agrupados por: proyectos en los que participan
        /*
        employees.stream()
                .map(Empleado::getProyectos)
                .collect(Collectors.toCollection(ArrayList::new))
                .forEach(System.out::println);


         */

        // Muestra el numero de empleados que tienen cada habilidad
        Map<String, Long> habilidadesEmpleados = employees.stream()
                .flatMap(empleado -> empleado.getHabilidades().stream())
                .collect(Collectors.groupingBy(habilidad -> habilidad, Collectors.counting()));

        System.out.println(habilidadesEmpleados);

        System.out.println("==".repeat(20));
        System.out.println("Empleados ordenados por salario: ");

        // Ordenar los empleados por su salario en orden descendente
        employees.stream()
                .sorted(Comparator.comparing(Empleado::getSalario).reversed())
                .forEach(System.out::println);


        System.out.println("==".repeat(45));
        System.out.println("Empleado con el salario mas alto: ");

        // Empleado con el salario más alto
        Empleado empleadoMayorSalario = employees.stream()
                .max(Comparator.comparing(Empleado::getSalario))
                .get();

        System.out.println("Empleado: "+empleadoMayorSalario);

        System.out.println("==".repeat(45));
        System.out.println("Empleado con el salario más bajo con más de 30 años: ");

        Optional<Empleado> empleadoTmp = employees.stream()
                .filter(empleado -> empleado.getEdad() > 30)
                .min(Comparator.comparing(Empleado::getSalario));

        // Si encuentra el empleado se muestra, si no, mostrar otro mensaje
        if (empleadoTmp.isPresent()){

            Empleado empleadoSalarioMenor = empleadoTmp.get();

            System.out.println("Empleado con menor salario mayor a 30 años: "+empleadoSalarioMenor);
        } else {
            System.out.println("No se encontró el empleado con esas condiciones");
        }

        System.out.println("==".repeat(45));

        // Mostrar al empleado con salario más alto con menos de 30 años y que participe en más de un  proyecto

        System.out.println("Empleado con salario más alto con menos de 30 años y que participe en más de un proyecto");

        Empleado eTmp = employees.stream()
                .filter(empleado -> empleado.getEdad()<30)
                .filter(empleado -> empleado.getProyectos().size() > 1)
                .max(Comparator.comparing(Empleado::getSalario))
                .orElse(null);

        if (eTmp != null){
            System.out.println(eTmp);
        } else {
            System.out.println("No se encontró ningún empleado bajo esos criterios: "+null);
        }

    }
}
