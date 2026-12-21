package data;

import model.Cliente;
import model.Reserva;
import java.util.ArrayList;

/**
 * Clase encargada de gestionar el registro y la administración
 * de clientes y reservas de servicios turísticos.
 */
public class GestorReservas {

    // Listas que almacenan los registros
    private ArrayList<Reserva> listaReservas;
    private ArrayList<Cliente> listaClientes;

    // Constructor
    public GestorReservas() {
        this.listaReservas = new ArrayList<>();
        this.listaClientes = new ArrayList<>();
    }

    // Método para agregar una reserva
    public void agregarReserva(Reserva reserva) {
        if (reserva == null) {
            throw new IllegalArgumentException(
                    "La reserva no puede ser nula.");
        }

        listaReservas.add(reserva);
    }

    // Método para registrar un cliente
    public void agregarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException(
                    "El cliente no puede ser nulo.");
        }

        listaClientes.add(cliente);
    }

    // Getter de las reservas
    public ArrayList<Reserva> getListaReservas() {
        return new ArrayList<>(listaReservas);
    }

    // Getter de los clientes
    public ArrayList<Cliente> getListaClientes() {
        return new ArrayList<>(listaClientes);
    }

    // Método para generar un resumen de las reservas
    public String generarResumen() {

        StringBuilder sb = new StringBuilder();

        sb.append("===== RESERVAS REGISTRADAS =====\n\n");

        if (listaReservas.isEmpty()) {
            sb.append("No existen reservas registradas.");
        } else {
            for (Reserva reserva : listaReservas) {
                sb.append(reserva);
                sb.append("\n\n-----------------------------\n\n");
            }
        }

        return sb.toString();
    }
}