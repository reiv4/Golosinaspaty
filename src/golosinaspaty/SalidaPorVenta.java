package golosinaspaty;

public class SalidaPorVenta extends MovimientoExistencia {

    private int numeroVenta;

    // usamos super para guardar los datos que tiene cualquier movimiento
    public SalidaPorVenta(Producto producto, int cantidad, String fecha, int numeroVenta) {
        super(producto, cantidad, fecha);

        if (numeroVenta <= 0) {
            throw new IllegalArgumentException("El numero de venta debe ser mayor que cero.");
        }

        this.numeroVenta = numeroVenta;
    }

    public int getNumeroVenta() {
        return numeroVenta;
    }

    // indicamos que este movimiento es una salida por venta
    @Override
    public String getTipo() {
        return "Salida por venta";
    }
    
    // las ventas disminuyen las unidades del inventario
    @Override
    public int getEfectoStock() {
        return -cantidad;
    }

    // mostramos los datos del movimiento y añadimos el numero de venta
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Numero de venta: " + numeroVenta);
    }
}
