package model;

/**
 * Clase que representa un tour de la agencia Llanquihue Tour.
 * Hereda nombre y duración de ServicioTuristico.
 * Utiliza composición con Financiamiento y CategoriaTour.
 */
public class Tour extends ServicioTuristico {

    // Atributos privados
    private String ubicacion;
    private int precio;
    private Financiamiento financiamiento;
    private CategoriaTour categoria;

    // Constructor de la clase
    public Tour(String nombre, String ubicacion, double duracionHoras,
                int precio, String tipoFinanciamiento, String descripcion,
                String nombreCategoria, String descripcionCategoria) {

        super(nombre, duracionHoras);

        setUbicacion(ubicacion);
        setPrecio(precio);

        this.financiamiento = new Financiamiento(
                tipoFinanciamiento, descripcion);

        this.categoria = new CategoriaTour(
                nombreCategoria, descripcionCategoria);
    }

    // Getter y setter de ubicación
    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        if (ubicacion == null || ubicacion.trim().isEmpty()) {
            throw new IllegalArgumentException("La ubicación no puede estar vacía.");
        }
        this.ubicacion = ubicacion.trim();
    }

    // Getter y setter de precio
    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        this.precio = precio;
    }

    // Getters de composición
    public Financiamiento getFinanciamiento() {
        return financiamiento;
    }

    public CategoriaTour getCategoria() {
        return categoria;
    }

    // Sobrescritura del método heredado
    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion()
                + ", Ubicación: " + ubicacion
                + ", Precio: " + precio
                + ", " + financiamiento
                + ", " + categoria;
    }

    // Representación del objeto como texto
    @Override
    public String toString() {
        return mostrarInformacion();
    }
}