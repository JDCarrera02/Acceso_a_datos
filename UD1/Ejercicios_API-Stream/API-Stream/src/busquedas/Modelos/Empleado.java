package busquedas.Modelos;

public class Empleado {

    private String nombre, departamento;

    public Empleado(String nombre, String departamento) {
        this.nombre = nombre;
        this.departamento = departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    @Override
    public String toString() {
        return " | Nombre:" + nombre +
                " | Departamento:" + departamento;
    }
}