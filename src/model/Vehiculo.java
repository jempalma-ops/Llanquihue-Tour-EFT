package model;

import interfaces.Registrable;

/**
 * Clase que representa un vehículo de Llanquihue Tour.
 * Hereda el atributo nombre de RecursoAgencia e implementa Registrable.
 */
public class Vehiculo extends RecursoAgencia implements Registrable {

    // Atributo privado
    private String patente;

    // Constructor
    public Vehiculo(String patente, String modelo) {
        super(modelo);
        setPatente(patente);
    }

    // Getter y Setter de la patente
    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        if (patente == null || patente.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La patente no puede estar vacía."
            );
        }

        this.patente = patente.trim().toUpperCase();
    }

    // Método que devuelve el resumen del vehículo
    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] Modelo: " + getNombre()
                + " | Patente: " + patente;
    }

    // Método para representar el objeto como texto
    @Override
    public String toString() {
        return mostrarResumen();
    }
}