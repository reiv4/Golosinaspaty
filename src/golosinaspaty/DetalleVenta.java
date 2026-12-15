package golosinaspaty;

public class DetalleVenta implements Mostrable, Calculable{
    private final Producto producto;
    private final int cantidad;
    private final double precioAplicado;
    private final double subtotal;
    
    public DetalleVenta(Producto producto, int cantidad) {
        this(producto, cantidad, consultarPrecio(producto));
    }
    
    public DetalleVenta(Producto producto, int cantidad, double precioAplicado) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        if (!Double.isFinite(precioAplicado) || precioAplicado <= 0) {
            throw new IllegalArgumentException("El precio aplicado debe ser positivo y finito");
        }

        this.producto = producto;
        this.cantidad = cantidad;
        this.precioAplicado = precioAplicado;
        this.subtotal = calcularSubtotal();

        if (!Double.isFinite(this.subtotal)) {
            throw new IllegalArgumentException("El subtotal calculado no es valido");
        }
    }
    
    private static double consultarPrecio(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        return producto.getPrecio();
    }
    
    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioAplicado() {
        return precioAplicado;
    }

    public double getSubtotal() {
        return subtotal;
    }
    
    public double calcularSubtotal() {
        return cantidad * precioAplicado;
    }
    @Override
    public double calcularImporte() {
    return subtotal;
}
    
    @Override
    public void mostrarDatos() {
        System.out.printf("%s | %s | Cantidad: %d | Precio: S/ %.2f | Subtotal: S/ %.2f%n",
            producto.getCodigo(), producto.getNombre(),
            cantidad, precioAplicado, subtotal);
}
}
