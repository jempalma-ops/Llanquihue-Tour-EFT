package data;

import interfaces.Registrable;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;
import java.util.ArrayList;

/**
 * Clase encargada de gestionar las entidades de Llanquihue Tour.
 * Almacena distintos tipos de objetos mediante la interfaz Registrable.
 */
public class GestorEntidades {

    // Colección genérica de tipo Registrable
    private ArrayList<Registrable> listaEntidades;

    // Constructor para inicializar la lista de entidades
    public GestorEntidades() {
        this.listaEntidades = new ArrayList<>();
    }

    // Método para agregar entidades a la colección
    public void agregarEntidad(Registrable entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException(
                    "No se puede agregar una entidad nula."
            );
        }

        listaEntidades.add(entidad);
    }

    // Método para generar el resumen de todas las entidades
    public String generarResumen() {

        StringBuilder sb = new StringBuilder("=== RESUMEN DE REGISTROS ===\n\n");

        int cantGuias = 0;
        int cantVehiculos = 0;
        int cantColaboradores = 0;

        // Recorrer la colección mediante for-each
        for (Registrable item : listaEntidades) {

            sb.append(item.mostrarResumen()).append("\n");

            // Identificar el tipo de entidad mediante instanceof
            if (item instanceof GuiaTuristico) {
                cantGuias++;
            } else if (item instanceof Vehiculo) {
                cantVehiculos++;
            } else if (item instanceof ColaboradorExterno) {
                cantColaboradores++;
            }
        }

        // Mostrar el conteo de entidades registradas
        sb.append("\n=== TOTAL DE REGISTROS ===")
                .append("\nGuías turísticos: ").append(cantGuias)
                .append("\nVehículos: ").append(cantVehiculos)
                .append("\nColaboradores externos: ").append(cantColaboradores);

        return sb.toString();
    }

    // Getter que devuelve una copia de la lista de entidades
    public ArrayList<Registrable> getLista() {
        return new ArrayList<>(listaEntidades);
    }
}