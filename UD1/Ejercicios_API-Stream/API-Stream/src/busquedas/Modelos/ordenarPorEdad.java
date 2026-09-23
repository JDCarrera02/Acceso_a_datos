package busquedas.Modelos;

import java.util.Comparator;

public class ordenarPorEdad implements Comparator<Persona> {
    /*
    * Esta clase implementa la interfaz Comparator.
    * Se utiliza para ordenar una lista de tipo Persona utilizando el atributo "edad" de manera descendente
    * */

    @Override
    public int compare(Persona e1, Persona e2) {
        return Integer.compare(e2.getEdad(), e1.getEdad());
    }
}
