
package golosinaspaty;

public class MovimientoExistencia {

    // Atributos protected para que las clases hijas puedan usarlos
    protected Producto producto;
    protected int cantidad;
    protected String fecha;

   // en el constructor llama a los setters, que validan los datos
    public MovimientoExistencia(Producto producto, int cantidad, String fecha) {
        setProducto(producto);
        setCantidad(cantidad);
        setFecha(fecha);
    }

    private void setProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        this.producto = producto;
    }

    private void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0.");
        }
        this.cantidad = cantidad;
    }

    private void setFecha(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new IllegalArgumentException("La fecha no puede estar vaciaa.");
        }
        this.fecha = fecha.trim();
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getFecha() {
        return fecha;
    }

    public String getTipo() {
        return "Movimiento";
    }
    // Las subclases pueden llamaa a super.mostrarDatos() y agregan lo suyo
    public void mostrarDatos() {
        System.out.println("Tipo:     "+getTipo());
        System.out.println("Producto: "+producto.getCodigo()+" - "+ producto.getNombre());
        System.out.println("Cantidad: "+cantidad);
        System.out.println("Fecha:    "+fecha);
    }
}