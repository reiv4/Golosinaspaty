package golosinaspaty;
import java.util.ArrayList; 

public class Venta implements Comprobante{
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
                "El numero de venta debe ser mayor que 0.");
        }
        this.numeroVenta = numeroVenta;
    }
    private void setFecha(String fecha) {
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La fecha no puede ser nula ni vacia.");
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
    public void agregarDetalle(Producto producto, int cantidad) {
       DetalleVenta detalle = new DetalleVenta(producto, cantidad);
        detalles.add(detalle);
        calcularTotal();
    }
    public boolean verificarDisponibilidad() {
         if (detalles.isEmpty()) {
        return false;
    }
    for (int i = 0; i < detalles.size(); i++) {
        String codigo = detalles.get(i).getProducto().getCodigo();
        boolean productoVerificado = false;

        for (int k = 0; k < i; k++) {
            if (detalles.get(k).getProducto().getCodigo().equals(codigo)) {
                productoVerificado = true;
                break;
            }
        }
        if (!productoVerificado) {
            int cantidadTotal = 0;
            for (int j = 0; j < detalles.size(); j++) {
                if (detalles.get(j).getProducto().getCodigo().equals(codigo)) {
                    cantidadTotal += detalles.get(j).getCantidad();
                }
            }
            if (!detalles.get(i).getProducto().hayStock(cantidadTotal)) {
                return false;
            }
        }
    }
      return true;
  }
    public double calcularTotal() {
        double suma = 0.0;
        for (DetalleVenta d : detalles) {
            suma += d.getSubtotal();
        }
        this.total = suma;
        return total;
    }
    @Override
    public void mostrarDatos() {
        System.out.println("Venta N°: " + numeroVenta);
        System.out.println("Fecha: " + fecha);
        System.out.printf("Total: S/ %.2f%n", calcularTotal());
        }
    @Override
    public double calcularImporte() {
    return calcularTotal();
    }

    @Override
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
    
    



