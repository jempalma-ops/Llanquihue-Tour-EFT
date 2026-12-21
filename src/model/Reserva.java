package model;

/**
 * Clase que representa una reserva de un servicio turístico
 * realizada por un cliente de Llanquihue Tour.
 */
public class Reserva {

    // Atributos privados
    private int codigo;
    private Cliente cliente;
    private ServicioTuristico servicio;
    private String fecha;
    private int cantidadPersonas;
    private String estado;

    // Constructor
    public Reserva(int codigo, Cliente cliente, ServicioTuristico servicio,
                   String fecha, int cantidadPersonas) {

        setCodigo(codigo);
        setCliente(cliente);
        setServicio(servicio);
        setFecha(fecha);
        setCantidadPersonas(cantidadPersonas);

        this.estado = "Pendiente";
    }

    // Getter y setter del código
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (codigo <= 0) {
            throw new IllegalArgumentException(
                    "El código debe ser mayor que cero.");
        }
        this.codigo = codigo;
    }

    // Getter y setter del cliente
    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un cliente.");
        }
        this.cliente = cliente;
    }

    // Getter y setter del servicio
    public ServicioTuristico getServicio() {
        return servicio;
    }

    public void setServicio(ServicioTuristico servicio) {
        if (servicio == null) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un servicio turístico.");
        }
        this.servicio = servicio;
    }

    // Getter y setter de la fecha
    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La fecha no puede estar vacía.");
        }
        this.fecha = fecha.trim();
    }

    // Getter y setter de cantidad de personas
    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        if (cantidadPersonas <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de personas debe ser mayor que cero.");
        }
        this.cantidadPersonas = cantidadPersonas;
    }

    // Getter y setter del estado
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El estado no puede estar vacío.");
        }
        this.estado = estado.trim();
    }

    // Representación de la información de la reserva
    @Override
    public String toString() {
        return "Código de reserva: " + codigo
                + "\nCliente: " + cliente.getNombre()
                + "\nServicio: " + servicio.getNombre()
                + "\nFecha: " + fecha
                + "\nCantidad de personas: " + cantidadPersonas
                + "\nEstado: " + estado;
    }
}