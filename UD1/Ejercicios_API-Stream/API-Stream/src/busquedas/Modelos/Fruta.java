package busquedas.Modelos;

public class Fruta {
    private String nombre, color;

    public Fruta(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "nombre:'" + nombre + '\'' +
                ", color:'" + color + '\'' +
                '}';
    }
}
