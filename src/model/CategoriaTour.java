package model;

/**
 * Clase que representa la categoría a la que pertenece un tour.
 */
public class CategoriaTour {

    // Atributos privados
    private String nombre;
    private String descripcion;

    // Constructor
    public CategoriaTour(String nombre, String descripcion) {
        setNombre(nombre);
        setDescripcion(descripcion);
    }

    // Getter y setter del nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre de la categoría no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    // Getter y setter de la descripción
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La descripción de la categoría no puede estar vacía.");
        }
        this.descripcion = descripcion.trim();
    }

    // Representación del objeto como texto
    @Override
    public String toString() {
        return "Categoría: " + nombre
                + ", Descripción: " + descripcion;
    }
}