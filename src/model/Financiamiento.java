package model;

/**
 * Clase que representa el tipo de financiamiento
 * asociado a un tour de la agencia Llanquihue Tour.
 */
public class Financiamiento {

    // Atributos privados
    private String tipo;
    private String descripcion;

    // Constructor
    public Financiamiento(String tipo, String descripcion) {
        setTipo(tipo);
        setDescripcion(descripcion);
    }

    // Getter y setter del tipo
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El tipo de financiamiento no puede estar vacío.");
        }
        this.tipo = tipo.trim();
    }

    // Getter y setter de la descripción
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La descripción del financiamiento no puede estar vacía.");
        }
        this.descripcion = descripcion.trim();
    }

    // Representación del objeto como texto
    @Override
    public String toString() {
        return "Tipo de financiamiento: " + tipo
                + ", Descripción: " + descripcion;
    }
}