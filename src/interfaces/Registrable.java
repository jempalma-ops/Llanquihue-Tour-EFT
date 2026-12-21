package interfaces;

/**
 * Interfaz que establece un comportamiento común
 * para las entidades registrables de Llanquihue Tour.
 * Define el método que deben implementar las clases
 * que representan recursos de la agencia.
 */
public interface Registrable {

    // Método para mostrar el resumen de cada entidad
    String mostrarResumen();
}