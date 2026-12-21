package model;

/**
 * Superclase que representa los servicios turísticos de la agencia Llanquihue Tour.
 * Contiene los atributos comunes que hereda la subclase Tour.
 */
public class ServicioTuristico {

    // Atributos privados
    private String nombre;
    private double duracionHoras;

    // Constructor de la clase
    public ServicioTuristico(String nombre, double duracionHoras) {
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
    }

    // Getter y setter de nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    // Getter y setter de duracion en horas
    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        if (duracionHoras <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor que cero.");
        }
        this.duracionHoras = duracionHoras;
    }

    // Método que entrega la información del servicio
    public String mostrarInformacion() {
        return "Servicio: " + nombre
                + ", Duración: " + duracionHoras + " horas";
    }
}