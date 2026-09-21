package Maps;

import java.util.HashMap;
import java.util.Map;

class PaisesCapitales {
    public static void main(String[] args) {
        Map<String,String>paisesCapitales = new HashMap<>();

        paisesCapitales.put("Espania","Madrid");
        paisesCapitales.put("Alemania","Berlin");
        paisesCapitales.put("Brasil","Brasilia");
        paisesCapitales.put("Colombia","Bogota");
        paisesCapitales.put("Portugal","Lisboa");

        System.out.println(paisesCapitales);
    }
}
