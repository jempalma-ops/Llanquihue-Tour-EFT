package app;

import data.GestorDatos;
import data.GestorEntidades;
import data.GestorReservas;

import model.Cliente;
import model.Ubicacion;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;
import model.ServicioTuristico;
import model.Tour;
import model.Reserva;

import utils.ValidadorRut;

import javax.swing.JOptionPane;
import java.util.List;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // Creación de los gestores
        GestorEntidades gestor = new GestorEntidades();

        GestorDatos gestorDatos = new GestorDatos();
        gestorDatos.cargarTours();

        GestorReservas gestorReservas = new GestorReservas();

        boolean salir = false;

        // Menú principal
        while (!salir) {

            String menu = "BIENVENIDO AL SISTEMA DE GESTIÓN - LLANQUIHUE TOUR\n\n"
                    + "Seleccione el área que desea gestionar.\n"
                    + "1. Gestión turística\n"
                    + "2. Gestión logística\n"
                    + "3. Salir\n\n"
                    + "Seleccione una opción:";

            String opcion = JOptionPane.showInputDialog(null, menu);

            if (opcion == null) {
                break;
            }

            switch (opcion) {

                case "1":
                    menuGestionTuristica(gestorReservas, gestorDatos);
                    break;

                case "2":
                    menuGestionLogistica(gestor);
                    break;

                case "3":
                    salir = true;
                    JOptionPane.showMessageDialog(null,
                            "Gracias por utilizar Llanquihue Tours.");
                    break;

                default:
                    JOptionPane.showMessageDialog(null,
                            "Opción no válida.");
            }
        }
    }

    // Menú de gestión turística
    private static void menuGestionTuristica(
            GestorReservas gestorReservas,
            GestorDatos gestorDatos) {

        boolean volver = false;

        while (!volver) {

            String menu = "GESTIÓN TURÍSTICA\n"
                    + "========================\n"
                    + "1. Registrar cliente\n"
                    + "2. Registrar reserva\n"
                    + "3. Mostrar reservas\n"
                    + "4. Mostrar servicios turísticos\n"
                    + "5. Volver al menú principal\n\n"
                    + "Seleccione una opción:";

            String opcion = JOptionPane.showInputDialog(null, menu);

            if (opcion == null) {
                break;
            }

            switch (opcion) {

                case "1":
                    registrarCliente(gestorReservas);
                    break;

                case "2":
                    registrarReserva(gestorReservas, gestorDatos);
                    break;

                case "3":
                    mostrarReservas(gestorReservas);
                    break;

                case "4":
                    mostrarServicios(gestorDatos);
                    break;

                case "5":
                    volver = true;
                    break;

                default:
                    JOptionPane.showMessageDialog(null,
                            "Opción no válida.");
            }
        }
    }

    // Menú de gestión logística
    private static void menuGestionLogistica(GestorEntidades gestor) {

        boolean volver = false;

        while (!volver) {

            String menu = "GESTIÓN LOGÍSTICA\n"
                    + "========================\n"
                    + "1. Registrar guía turístico\n"
                    + "2. Registrar vehículo\n"
                    + "3. Registrar colaborador externo\n"
                    + "4. Mostrar registros\n"
                    + "5. Volver al menú principal\n\n"
                    + "Seleccione una opción:";

            String opcion = JOptionPane.showInputDialog(null, menu);

            if (opcion == null) {
                break;
            }

            switch (opcion) {

                case "1":
                    registrarGuia(gestor);
                    break;

                case "2":
                    registrarVehiculo(gestor);
                    break;

                case "3":
                    registrarColaborador(gestor);
                    break;

                case "4":
                    mostrarRegistros(gestor);
                    break;

                case "5":
                    volver = true;
                    break;

                default:
                    JOptionPane.showMessageDialog(null,
                            "Opción no válida.");
            }
        }
    }

    // Método para registrar un guía turístico
    public static void registrarGuia(GestorEntidades gestor) {

        String nombre = JOptionPane.showInputDialog(
                "Ingrese nombre del guía:");

        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nombre no puede estar vacío.");
            return;
        }

        String idioma = JOptionPane.showInputDialog(
                "Ingrese idioma:");

        if (idioma == null || idioma.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El idioma no puede estar vacío.");
            return;
        }

        String especialidad = JOptionPane.showInputDialog(
                "Ingrese especialidad:");

        if (especialidad == null || especialidad.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La especialidad no puede estar vacía.");
            return;
        }

        GuiaTuristico guia = new GuiaTuristico(
                nombre.trim(), idioma.trim(), especialidad.trim());

        gestor.agregarEntidad(guia);

        JOptionPane.showMessageDialog(null,
                "Guía turístico registrado correctamente.");
    }

    // Método para registrar un vehículo
    public static void registrarVehiculo(GestorEntidades gestor) {

        String patente = JOptionPane.showInputDialog(
                "Ingrese patente del vehículo:");

        if (patente == null || patente.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La patente no puede estar vacía.");
            return;
        }

        String modelo = JOptionPane.showInputDialog(
                "Ingrese modelo del vehículo:");

        if (modelo == null || modelo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El modelo no puede estar vacío.");
            return;
        }

        Vehiculo vehiculo = new Vehiculo(
                patente.trim().toUpperCase(), modelo.trim());

        gestor.agregarEntidad(vehiculo);

        JOptionPane.showMessageDialog(null,
                "Vehículo registrado correctamente.");
    }

    // Método para registrar un colaborador externo
    public static void registrarColaborador(GestorEntidades gestor) {

        String nombre = JOptionPane.showInputDialog(
                "Ingrese nombre del colaborador:");

        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nombre no puede estar vacío.");
            return;
        }

        String servicio = JOptionPane.showInputDialog(
                "Ingrese servicio que ofrece:");

        if (servicio == null || servicio.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El servicio no puede estar vacío.");
            return;
        }

        String empresa = JOptionPane.showInputDialog(
                "Ingrese empresa:");

        if (empresa == null || empresa.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La empresa no puede estar vacía.");
            return;
        }

        ColaboradorExterno colaborador =
                new ColaboradorExterno(
                        nombre.trim(), servicio.trim(), empresa.trim());

        gestor.agregarEntidad(colaborador);

        JOptionPane.showMessageDialog(null,
                "Colaborador externo registrado correctamente.");
    }

    // Método para mostrar el resumen de las entidades
    public static void mostrarRegistros(GestorEntidades gestor) {

        if (gestor.getLista().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No existen registros para mostrar.");
            return;
        }

        JOptionPane.showMessageDialog(
                null,
                gestor.generarResumen(),
                "Llanquihue Tours - Resumen",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Método para mostrar los servicios turísticos
    public static void mostrarServicios(GestorDatos gestorDatos) {

        List<Tour> tours = gestorDatos.getTours();

        if (tours.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No existen servicios turísticos disponibles.");
            return;
        }

        StringBuilder sb = new StringBuilder(
                "=== SERVICIOS TURÍSTICOS ===\n\n");

        for (Tour tour : tours) {
            sb.append(tour.mostrarInformacion()).append("\n\n");
        }

        JOptionPane.showMessageDialog(
                null,
                sb.toString(),
                "Servicios turísticos",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Método para registrar un cliente
    private static void registrarCliente(GestorReservas gestorReservas) {

        String nombre = JOptionPane.showInputDialog(
                "Ingrese el nombre del cliente:");

        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nombre no puede estar vacío.");
            return;
        }

        String rut = JOptionPane.showInputDialog(
                "Ingrese el RUT del cliente:");

        if (rut == null || rut.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El RUT no puede estar vacío.");
            return;
        }

        if (!ValidadorRut.validarRut(rut)) {
            JOptionPane.showMessageDialog(null,
                    "El RUT ingresado no tiene un formato válido.");
            return;
        }

        String telefono = JOptionPane.showInputDialog(
                "Ingrese el teléfono del cliente:");

        if (telefono == null || telefono.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El teléfono no puede estar vacío.");
            return;
        }

        String direccion = JOptionPane.showInputDialog(
                "Ingrese la dirección:");

        if (direccion == null || direccion.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La dirección no puede estar vacía.");
            return;
        }

        String ciudad = JOptionPane.showInputDialog(
                "Ingrese la ciudad:");

        if (ciudad == null || ciudad.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La ciudad no puede estar vacía.");
            return;
        }

        String region = JOptionPane.showInputDialog(
                "Ingrese la región:");

        if (region == null || region.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La región no puede estar vacía.");
            return;
        }


        String correo;

        while (true) {

            correo = JOptionPane.showInputDialog(
                    "Ingrese el correo electrónico:");

            if (correo == null) {
                return;
            }

            correo = correo.trim();

            if (correo.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "El correo no puede estar vacío.");
                continue;
            }

            if (correo.contains("@") &&
                    correo.indexOf("@") < correo.lastIndexOf(".") &&
                    correo.lastIndexOf(".") < correo.length() - 1) {

                break;
            }

            JOptionPane.showMessageDialog(null,
                    "Ingrese un correo electrónico válido.\n"
                            + "Ejemplo: usuario@gmail.com");
        }

        // Crear el objeto Ubicacion
        Ubicacion ubicacion = new Ubicacion(
                direccion, ciudad, region);

        // Crear el objeto Cliente
        Cliente cliente = new Cliente(
                nombre, rut, telefono, ubicacion, correo);

        // Agregar el cliente al gestor
        gestorReservas.agregarCliente(cliente);

        JOptionPane.showMessageDialog(null,
                "Cliente registrado correctamente.\n\n" + cliente);
    }

    // Método para registrar una reserva
    private static void registrarReserva(
            GestorReservas gestorReservas,
            GestorDatos gestorDatos) {

        // Comprobar que existan clientes
        if (gestorReservas.getListaClientes().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Primero debe registrar un cliente.");
            return;
        }

        // Obtener los tours cargados desde el archivo
        List<Tour> tours = gestorDatos.getTours();

        if (tours.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No existen servicios turísticos disponibles.");
            return;
        }

        // Preparar la lista de clientes
        Cliente[] clientes = gestorReservas.getListaClientes()
                .toArray(new Cliente[0]);

        Cliente cliente = (Cliente) JOptionPane.showInputDialog(
                null,
                "Seleccione el cliente:",
                "Registro de reserva",
                JOptionPane.QUESTION_MESSAGE,
                null,
                clientes,
                clientes[0]);

        if (cliente == null) return;

        // Preparar las opciones de tours
        String[] opcionesTours = new String[tours.size()];

        for (int i = 0; i < tours.size(); i++) {
            opcionesTours[i] = tours.get(i).mostrarInformacion();
        }

        // Seleccionar el tour
        String tourSeleccionado =
                (String) JOptionPane.showInputDialog(
                        null,
                        "Seleccione el servicio turístico:",
                        "Registro de reserva",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        opcionesTours,
                        opcionesTours[0]);

        if (tourSeleccionado == null) return;

        int indiceTour = Arrays.asList(
                opcionesTours).indexOf(tourSeleccionado);

        if (indiceTour < 0) return;

        // El objeto Tour también es un ServicioTuristico
        ServicioTuristico servicio = tours.get(indiceTour);

        // Solicitar fecha
        String fecha = JOptionPane.showInputDialog(
                "Ingrese la fecha de la reserva:");

        if (fecha == null || fecha.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La fecha no puede estar vacía.");
            return;
        }

        // Solicitar cantidad de personas
        String cantidadTexto = JOptionPane.showInputDialog(
                "Ingrese la cantidad de personas:");

        if (cantidadTexto == null || cantidadTexto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La cantidad de personas no puede estar vacía.");
            return;
        }

        try {

            int cantidadPersonas =
                    Integer.parseInt(cantidadTexto.trim());

            if (cantidadPersonas <= 0) {
                JOptionPane.showMessageDialog(null,
                        "La cantidad de personas debe ser mayor que cero.");
                return;
            }

            // Generar código de reserva
            int codigo = gestorReservas.getListaReservas().size() + 1;

            // Crear y registrar la reserva
            Reserva reserva = new Reserva(
                    codigo, cliente, servicio, fecha, cantidadPersonas);

            gestorReservas.agregarReserva(reserva);

            JOptionPane.showMessageDialog(null,
                    "Reserva registrada correctamente.\n\n" + reserva);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(null,
                    "Debe ingresar una cantidad de personas válida.");
        }
    }

    // Método para mostrar las reservas registradas
    private static void mostrarReservas(GestorReservas gestorReservas) {

        if (gestorReservas.getListaReservas().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No existen reservas registradas.");
            return;
        }

        JOptionPane.showMessageDialog(
                null,
                gestorReservas.generarResumen(),
                "Llanquihue Tours - Reservas",
                JOptionPane.INFORMATION_MESSAGE);
    }
}