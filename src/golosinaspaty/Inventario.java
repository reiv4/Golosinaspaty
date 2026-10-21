package golosinaspaty;
import java.util.ArrayList;
public class Inventario {

    public static final int STOCK_MINIMO = 5;
    private static int totalRegistrados = 0;
    private String nombreBodega;
    private final ArrayList<Producto> productos;

    public Inventario() {
        setNombreBodega("Golosinas Paty");
        this.productos = new ArrayList<>();
    }

    public Inventario(String nombreBodega) {
        setNombreBodega(nombreBodega);
        this.productos = new ArrayList<>();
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
            System.out.printf("%s | %s | S/ %.2f | Stock: %d%n",
                    p.getCodigo(), p.getNombre(), p.getPrecio(), p.getExistencias());
        }
    }

    public void mostrarStockBajo() {
        System.out.println("Productos con menos de " + STOCK_MINIMO + " unidades:");
        boolean hayBajos = false;
        for (Producto p : productos) {
            if (p.getExistencias() < STOCK_MINIMO) {
                System.out.println("- " + p.getNombre() + " (" + p.getExistencias() + ")");
                hayBajos = true;
            }
        }
        if (!hayBajos) {
            System.out.println("No hay productos con stock bajo");
        }
    }

    public boolean registrarReposicion(String codigo, int cantidad) {
        Producto p = buscarProducto(codigo);
        return registrarReposicion(p, cantidad);
    }

    public boolean registrarReposicion(Producto p, int cantidad) {
        if (p == null || cantidad <= 0) {
            return false;
        }
        p.reponer(cantidad);
        return true;
    }

    public boolean hayStock(String codigo, int cantidad) {
        Producto p = buscarProducto(codigo);
        if (p == null || cantidad <= 0) {
            return false;
        }
        return p.getExistencias() >= cantidad;
    }

    public boolean descontarExistencias(String codigo, int cantidad) {
        Producto p = buscarProducto(codigo);
        if (p == null || cantidad <= 0) {
            return false;
        }
        return p.vender(cantidad);
    }
}