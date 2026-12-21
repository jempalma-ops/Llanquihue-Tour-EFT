package model;

import utils.ValidadorRut;

/**
 * Clase que representa a una persona vinculada a la organización Llanquihue Tour.
 * Contiene los datos comunes que hereda Cliente.
 * Mantiene una relación de composición con Ubicacion.
 */
public class Persona {

    // Atributos privados
    private String nombre;
    private String rut;
    private String telefono;
    private Ubicacion ubicacion;

    // Constructor de la clase
    public Persona(String nombre, String rut,
                   String telefono, Ubicacion ubicacion) {

        setNombre(nombre);
        setRut(rut);
        setTelefono(telefono);
        setUbicacion(ubicacion);
    }

    // Getter y setter del nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    // Getter y setter del RUT
    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (!ValidadorRut.validarRut(rut)) {
            throw new IllegalArgumentException("El RUT ingresado no es válido.");
        }
        this.rut = rut.trim();
    }

    // Getter y setter del teléfono
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El teléfono no puede estar vacío.");
        }
        this.telefono = telefono.trim();
    }

    // Getter y setter de ubicación
    public Ubicacion getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(Ubicacion ubicacion) {
        if (ubicacion == null) {
            throw new IllegalArgumentException(
                    "La ubicación no puede ser nula.");
        }
        this.ubicacion = ubicacion;
    }

    // Representación de la información de la persona
    @Override
    public String toString() {
        return "Nombre: " + nombre
                + "\nRUT: " + rut
                + "\nTeléfono: " + telefono
                + "\n" + ubicacion;
    }
}