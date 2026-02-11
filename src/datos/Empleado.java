package datos;
public class Empleado {
    // Tus variables (atributos)
    int idEmpleado;
    private String nombreEmpleado; // Asegúrate que esta exista

    // --- AGREGA ESTO ---

    // El SETTER para guardar el nombre
    public void setNombreEmpleado(String nombre) {
        this.nombreEmpleado = nombre;
    }

    // El GETTER para pedir el nombre
    public String getNombreEmpleado() {
        return nombreEmpleado;
    }
}