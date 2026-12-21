package model;

/**
 * Clase que representa la ubicación de una persona
 * vinculada a la agencia Llanquihue Tour.
 */
public class Ubicacion {

    // Atributos privados
    private String direccion;
    private String ciudad;
    private String region;

    // Constructor de la clase
    public Ubicacion(String direccion, String ciudad, String region) {
        setDireccion(direccion);
        setCiudad(ciudad);
        setRegion(region);
    }

    // Getter y setter de dirección
    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La dirección no puede estar vacía.");
        }
        this.direccion = direccion.trim();
    }

    // Getter y setter de ciudad
    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        if (ciudad == null || ciudad.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La ciudad no puede estar vacía.");
        }
        this.ciudad = ciudad.trim();
    }

    // Getter y setter de región
    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        if (region == null || region.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La región no puede estar vacía.");
        }
        this.region = region.trim();
    }

    // Representación del objeto como texto
    @Override
    public String toString() {
        return "Dirección: " + direccion
                + "\nCiudad: " + ciudad
                + "\nRegión: " + region;
    }
}