package golosinaspaty;

public class Reposicion extends MovimientoExistencia {

    private String proveedor;

    // con super usamos el constructor padre para guardar los datos del movimiento
    public Reposicion(Producto producto, int cantidad, String fecha, String proveedor) {
        super(producto, cantidad, fecha);

        if (proveedor == null || proveedor.trim().isEmpty()) {
            throw new IllegalArgumentException("El proveedor no puede estar vacio.");
        }

        this.proveedor = proveedor.trim();
    }

    public String getProveedor() {
        return proveedor;
    }
    
    // cambiamos el tipo para indicar que es una reposición
    @Override
    public String getTipo() {
        return "Reposicion";
    }
    
    // las reposiciones aumentan las unidades del inventario
    @Override
    public int getEfectoStock() {
        return cantidad;
    }

    // mostramos los datos del padre y agregamos el proveedor
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Proveedor: " + proveedor);
    }
}