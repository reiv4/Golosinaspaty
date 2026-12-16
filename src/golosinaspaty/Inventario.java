package golosinaspaty;
import java.util.ArrayList;
public class Inventario {

    public static final int STOCK_MINIMO = 5;
    private static int totalRegistrados = 0;
    private String nombreBodega;
    private final ArrayList<Producto> productos;
    private final ArrayList<MovimientoExistencia> movimientos;

    public Inventario() {
        setNombreBodega("Golosinas Paty");
        this.productos = new ArrayList<>();
        this.movimientos = new ArrayList<>();
    }

    public Inventario(String nombreBodega) {
        setNombreBodega(nombreBodega);
        this.productos = new ArrayList<>();
        this.movimientos = new ArrayList<>();
    }

    public String getNombreBodega() {
        return nombreBodega;
    }

    public void setNombreBodega(String nombreBodega) {
        if (nombreBodega == null || nombreBodega.equals("")) {
            throw new IllegalArgumentException("El nombre de la bodega no puede estar vacio");
        }
        this.nombreBodega = nombreBodega;
    }

    public ArrayList<Producto> getProductos() {
        return new ArrayList<>(productos);
    }

    public ArrayList<MovimientoExistencia> getMovimientos() {
        return new ArrayList<>(movimientos);
    }

    public int getCantidadProductos() {
        return productos.size();
    }

    public static int getTotalRegistrados() {
        return totalRegistrados;
    }

    public boolean agregarProducto(Producto p) {
        if (p == null) {
            return false;
        }
        if (buscarProducto(p.getCodigo()) != null) {
            return false;
        }
        productos.add(p);
        totalRegistrados++;
        return true;
    }

    public Producto buscarProducto(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public Producto buscarPorNombre(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public boolean actualizarPrecio(String codigo, double nuevoPrecio) {
        Producto p = buscarProducto(codigo);
        if (p == null || nuevoPrecio <= 0) {
            return false;
        }
        p.setPrecio(nuevoPrecio);
        return true;
    }

    public void mostrarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados");
            return;
        }
        System.out.println("PRODUCTOS DE " + nombreBodega);
        for (Producto p : productos) {
            System.out.println(p.getCodigo() + " - " + p.getNombre() + " - S/ " + p.getPrecio() + " - Stock: " + p.getStock());
        }
    }

    public void mostrarStockBajo() {
        System.out.println("Productos con menos de " + STOCK_MINIMO + " unidades:");
        boolean hayBajos = false;
        for (Producto p : productos) {
            if (p.getStock() < STOCK_MINIMO) {
                System.out.println("- " + p.getNombre() + " (" + p.getStock() + ")");
                hayBajos = true;
            }
        }
        if (!hayBajos) {
            System.out.println("No hay productos con stock bajo");
        }
    }

    private void registrarMovimiento(MovimientoExistencia m) {
        movimientos.add(m);
    }

    public boolean registrarReposicion(String codigo, int cantidad, String fecha, String proveedor) {
        Producto p = buscarProducto(codigo);
        return registrarReposicion(p, cantidad, fecha, proveedor);
    }

    public boolean registrarReposicion(Producto p, int cantidad, String fecha, String proveedor) {
        if (p == null || cantidad <= 0) {
            return false;
        }
        try {
            Reposicion r = new Reposicion(p, cantidad, fecha, proveedor);
            p.aumentarStock(cantidad);
            registrarMovimiento(r);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public boolean hayStock(String codigo, int cantidad) {
        Producto p = buscarProducto(codigo);
        if (p == null || cantidad <= 0) {
            return false;
        }
        return p.hayStock(cantidad);
    }

    public boolean descontarExistencias(String codigo, int cantidad, String fecha, int numeroVenta) {
        Producto p = buscarProducto(codigo);
        if (p == null || !p.hayStock(cantidad)) {
            return false;
        }
        try {
            SalidaPorVenta s = new SalidaPorVenta(p, cantidad, fecha, numeroVenta);
            p.reducirStock(cantidad);
            registrarMovimiento(s);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public void listarMovimientos() {
        if (movimientos.isEmpty()) {
            System.out.println("No hay movimientos registrados");
            return;
        }
        System.out.println("MOVIMIENTOS DE " + nombreBodega);
        for (MovimientoExistencia m : movimientos) {
            m.mostrarDatos();
            System.out.println("--------------------");
        }
    }
    
    // calculamos la diferencia entre las entradas y salidas de un producto
    public int calcularMovimientoNeto(String codigo) {
        int movimientoNeto = 0;
        // recorremos los movimientos registrados del inventario
        for (MovimientoExistencia m : movimientos) {
            if (m.getProducto().getCodigo().equals(codigo)) {
                movimientoNeto += m.getEfectoStock();
            }
        }
        return movimientoNeto;
    }
        public void listarReposiciones() {
        boolean hayReposiciones = false;
        System.out.println("REPOSICIONES DE " + nombreBodega);
        for (MovimientoExistencia m : movimientos) {
            if (m instanceof Reposicion) {
                Reposicion r = (Reposicion) m;
                System.out.println(r.getProducto().getNombre() + " - Cantidad: " + r.getCantidad() + " - Fecha: " + r.getFecha() + " - Proveedor: " + r.getProveedor());
                hayReposiciones = true;
            }
        }
        if (!hayReposiciones) {
            System.out.println("No hay reposiciones registradas");
        }
    }

    public double calcularValorInventario() {
        double total = 0;
        for (Producto p : productos) {
            Calculable c = p;
            total = total + c.calcularImporte();
        }
        return total;
    }
}