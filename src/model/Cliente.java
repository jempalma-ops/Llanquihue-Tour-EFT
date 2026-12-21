package model;

/**
 * Clase que representa a un cliente de Llanquihue Tour.
 * Hereda los atributos y métodos de la clase Persona
 * y agrega el correo electrónico como dato propio.
 */
public class Cliente extends Persona {

    // Atributo privado
    private String correo;

    // Constructor
    public Cliente(String nombre, String rut, String telefono,
                   Ubicacion ubicacion, String correo) {

        super(nombre, rut, telefono, ubicacion);
        setCorreo(correo);
    }

    // Getter y setter del correo
    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || !correo.trim().matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException(
                    "El correo electrónico no tiene un formato válido.");
        }

        this.correo = correo.trim();
    }

    // Sobrescritura del método toString()
    @Override
    public String toString() {
        return super.toString()
                + "\nCorreo: " + correo;
    }
}