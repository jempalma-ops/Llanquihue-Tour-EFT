package model;

import interfaces.Registrable;

/**
 * Clase que representa a un colaborador externo de Llanquihue Tour.
 * Hereda el atributo nombre de RecursoAgencia e implementa Registrable.
 */
public class ColaboradorExterno extends RecursoAgencia implements Registrable {

    // Atributos privados
    private String servicio;
    private String empresa;

    // Constructor de la clase
    public ColaboradorExterno(String nombre, String servicio, String empresa) {
        super(nombre);
        setServicio(servicio);
        setEmpresa(empresa);
    }

    // Getter y Setter del servicio
    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        if (servicio == null || servicio.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El servicio no puede estar vacío."
            );
        }

        this.servicio = servicio.trim();
    }

    // Getter y Setter de la empresa
    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        if (empresa == null || empresa.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La empresa no puede estar vacía."
            );
        }

        this.empresa = empresa.trim();
    }

    // Método que devuelve el resumen del colaborador
    @Override
    public String mostrarResumen() {
        return "[COLABORADOR EXTERNO] Nombre: " + getNombre()
                + " | Servicio: " + servicio
                + " | Empresa: " + empresa;
    }

    // Método para representar el objeto como texto
    @Override
    public String toString() {
        return mostrarResumen();
    }
}