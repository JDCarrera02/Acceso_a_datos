package ejercicios_basicos;

import java.util.Random;
import java.util.function.Supplier;

public class Ejer4 {
    public static void main(String[] args) {
        // Crear Supplier

        Supplier<Integer> random  = () -> new Random().nextInt(20);

        // Generar numeros
        for (int i = 0; i < 10; i++) {
            System.out.print(random.get()+" ");
        }
    }
}
