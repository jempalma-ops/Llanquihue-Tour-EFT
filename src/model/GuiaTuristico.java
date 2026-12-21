package model;

import interfaces.Registrable;

/**
 * Clase que representa a un guía turístico.
 * Hereda el atributo nombre de RecursoAgencia e implementa Registrable.
 */
public class GuiaTuristico extends RecursoAgencia implements Registrable {

    // Atributos privados
    private String idioma;
    private String especialidad;

    // Constructor
    public GuiaTuristico(String nombre, String idioma, String especialidad) {
        super(nombre);
        setIdioma(idioma);
        setEspecialidad(especialidad);
    }

    // Getter y Setter del idioma
    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        if (idioma == null || idioma.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El idioma no puede estar vacío."
            );
        }

        this.idioma = idioma.trim();
    }

    // Getter y Setter de la especialidad
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La especialidad no puede estar vacía."
            );
        }

        this.especialidad = especialidad.trim();
    }

    // Método que devuelve el resumen del guía
    @Override
    public String mostrarResumen() {
        return "[GUÍA TURÍSTICO] Nombre: " + getNombre()
                + " | Idioma: " + idioma
                + " | Especialidad: " + especialidad;
    }

    // Método para representar el objeto como texto
    @Override
    public String toString() {
        return mostrarResumen();
    }
}