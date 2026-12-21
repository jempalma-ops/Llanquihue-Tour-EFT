package model;

/**
 * Clase que representa los recursos de la agencia Llanquihue Tour.
 * Contiene el atributo común nombre, que será heredado por sus subclases.
 * Permite reutilizar información mediante la herencia.
 */
public class RecursoAgencia {

    // Atributo privado
    private String nombre;

    // Constructor
    public RecursoAgencia(String nombre) {
        setNombre(nombre);
    }

    // Getter
    public String getNombre() {
        return nombre;
    }

    // Setter con validación
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre del recurso no puede estar vacío."
            );
        }

        this.nombre = nombre.trim();
    }
}