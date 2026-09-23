package busquedas.Modelos;

import java.util.Comparator;

public class ordenarPorNombre implements Comparator<Persona> {

    /*
     * Esta clase implementa la interfaz Comparator,
     * la cual ordena una lista de tipo Persona, utilizando su atributo "nombre" de manera ascendente (lexicograficamente)
     * */

    @Override
    public int compare(Persona name1, Persona name2) {
        return name1.getNombre().compareTo(name2.getNombre());
    }
}
