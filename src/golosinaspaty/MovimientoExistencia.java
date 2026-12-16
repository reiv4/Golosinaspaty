
package golosinaspaty;
//guarda los datos comunes de todo movimiento e implementa la interfaz mostrable, por lo que debe mostrar los datos
public abstract class MovimientoExistencia implements Mostrable{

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
            throw new IllegalArgumentException("La fecha no puede estar vacia.");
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
    // cada clase hija lo implementa y devuelve su propio tipo
    public abstract String getTipo();
    
    // cada clase hija indica si el movimiento aumenta o disminuye el stock
    public abstract int getEfectoStock();
    
    // Las subclases pueden llamar a super.mostrarDatos() y agregan lo suyo
    @Override
    public void mostrarDatos() {
        System.out.println("Tipo:     "+getTipo());
        System.out.println("Producto: "+producto.getCodigo()+" - "+ producto.getNombre());
        System.out.println("Cantidad: "+cantidad);
        System.out.println("Fecha:    "+fecha);
    }
}