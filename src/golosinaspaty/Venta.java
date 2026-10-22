
package golosinaspaty;
import java.util.ArrayList; 

public class Venta {
  private int numeroVenta;
    private String fecha;
    private ArrayList<DetalleVenta> detalles;
    private double total;

    public Venta(int numeroVenta, String fecha) {
        setNumeroVenta(numeroVenta);
        setFecha(fecha);
        this.detalles = new ArrayList<>();
        this.total = 0.0;
    }

    private void setNumeroVenta(int numeroVenta) {
        if (numeroVenta <= 0) {
            throw new IllegalArgumentException(
                "El número de venta debe ser mayor que 0.");
        }
        this.numeroVenta = numeroVenta;
    }

    private void setFecha(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La fecha no puede ser nula ni vacía.");
        }
        this.fecha = fecha.trim();
    }

    public int getNumeroVenta() {
        return numeroVenta;
    }

    public String getFecha() {
        return fecha;
    }

    public ArrayList<DetalleVenta> getDetalles() {
        return new ArrayList<>(detalles);
    }

    public double getTotal() {
        return total;
    }

    // ---------- Métodos ----------

    /** Agrega un detalle a la venta y actualiza el total. */
    public void agregarDetalle(DetalleVenta detalle) {
        if (detalle == null) {
            throw new IllegalArgumentException(
                "El detalle de venta no puede ser nulo.");
        }
        detalles.add(detalle);
        calcularTotal();
    }

    public boolean verificarDisponibilidad() {
        if (detalles.isEmpty()) {
            return false;
        }
        for (DetalleVenta d : detalles) {
            if (!d.getProducto().hayStock(d.getCantidad())) {
                return false;
            }
        }
        return true;
    }

    /** Suma los subtotales de los detalles, guarda y devuelve el total. */
    public double calcularTotal() {
        double suma = 0.0;
        for (DetalleVenta d : detalles) {
            suma += d.getSubtotal();
        }
        this.total = suma;
        return total;
    }

    public void mostrarComprobante() {
        System.out.println("--------------------------------");
        System.out.println("        GOLOSINAS PATY");
        System.out.println("--------------------------------");
        System.out.println("Venta N°: " + numeroVenta);
        System.out.println("Fecha:    " + fecha);
        System.out.println("---------------------------------");
        if (detalles.isEmpty()) {
            System.out.println("(Sin productos)");
        } else {
            for (DetalleVenta d : detalles) {
                d.mostrarDatos();
            }
        }
        System.out.println("---------------------------------");
        System.out.printf("TOTAL: S/ %.2f%n", total);
        System.out.println("---------------------------------");
    }
}


