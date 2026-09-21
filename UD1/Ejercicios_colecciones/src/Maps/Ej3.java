package Maps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Ej3 {

    public static void main(String[] args) {
        // Crear objetos estudiante y añadirlos a una lista
        List<Estudiante> estudiantesList = new ArrayList<>();

        estudiantesList.add(new Estudiante("Pedro", 17, "DAM1"));
        estudiantesList.add(new Estudiante("Carlos", 20, "MEI2"));
        estudiantesList.add(new Estudiante("Pablo", 19, "DAM2"));
        estudiantesList.add(new Estudiante("Juan", 25, "Aviones"));

        // Llamar a la funcion
        Map<String,Estudiante> mapEstudiantes =listarEstudiantes(estudiantesList);

        // Imprimir resultados
        System.out.println(mapEstudiantes);
    }

    static Map<String,Estudiante> listarEstudiantes(List<Estudiante>estudiantes){

        if (!estudiantes.isEmpty()){

            Map<String,Estudiante> mapEstudiantes = new HashMap<>();

            for (Estudiante e: estudiantes){

                if (e != null){ // Verificar que el objeto estudiante actual no sea nulo o esté vacio
                    if (!e.getNombre().isEmpty()){ // Si el nombre no está vacio
                        mapEstudiantes.put(e.getNombre(), e);
                    }
                }
            }

            return mapEstudiantes; // Luego de comprobar y guardar los estudiantes en el map, se retorna
        }

        return new HashMap<>(); // Si la lista está vacia, se retorna un map vacio
    }


}