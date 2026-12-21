package data;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import model.Tour;
import utils.Validador;

/**
 * Clase encargada de leer los datos de los tours
 * desde un archivo de texto (tours.txt), validar sus registros
 * y almacenarlos en una colección ArrayList.
 */
public class GestorDatos {

    // Colección que almacena los tours
    private ArrayList<Tour> tours;

    // Constructor
    public GestorDatos() {
        this.tours = new ArrayList<>();
    }

    // Método para cargar los tours desde el archivo
    public void cargarTours() {

        // Limpiar la colección antes de cargar nuevamente
        tours.clear();

        try (BufferedReader lector = new BufferedReader(
                new FileReader("resources/tours.txt"))) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                // Ignorar líneas vacías
                if (linea.trim().isEmpty()) {
                    continue;
                }

                // Separar los datos utilizando punto y coma
                String[] datos = linea.split(";", -1);

                // Verificar que existan los ocho datos
                if (datos.length != 8) {
                    System.out.println(
                            "Registro inválido: cantidad de datos incorrecta. " + linea);
                    continue;
                }

                try {
                    // Obtener los datos del archivo
                    String nombre = datos[0].trim();
                    String ubicacion = datos[1].trim();
                    double duracionHoras = Double.parseDouble(datos[2].trim());
                    int precio = Integer.parseInt(datos[3].trim());
                    String tipoFinanciamiento = datos[4].trim();
                    String descripcionFinanciamiento = datos[5].trim();
                    String nombreCategoria = datos[6].trim();
                    String descripcionCategoria = datos[7].trim();

                    // Validar los datos
                    if (!Validador.validarTexto(nombre)
                            || !Validador.validarTexto(ubicacion)
                            || duracionHoras <= 0
                            || !Validador.validarPrecio(precio)
                            || !Validador.validarTexto(tipoFinanciamiento)
                            || !Validador.validarTexto(descripcionFinanciamiento)
                            || !Validador.validarTexto(nombreCategoria)
                            || !Validador.validarTexto(descripcionCategoria)) {

                        System.out.println("Datos incorrectos: " + linea);
                        continue;
                    }

                    // Crear el objeto Tour
                    Tour tour = new Tour(
                            nombre,
                            ubicacion,
                            duracionHoras,
                            precio,
                            tipoFinanciamiento,
                            descripcionFinanciamiento,
                            nombreCategoria,
                            descripcionCategoria
                    );

                    // Agregar el tour a la colección
                    tours.add(tour);

                } catch (NumberFormatException e) {
                    System.out.println(
                            "Error en los valores numéricos del registro: " + linea);

                } catch (IllegalArgumentException e) {
                    System.out.println(
                            "Error de validación en el registro: "
                                    + e.getMessage());
                }
            }

            System.out.println(
                    "Carga de tours finalizada. Total de tours cargados: "
                            + tours.size());

        } catch (IOException e) {
            System.out.println(
                    "Error al leer el archivo: " + e.getMessage());
        }
    }

    // Método para obtener los tours
    public ArrayList<Tour> getTours() {
        return new ArrayList<>(tours);
    }
}