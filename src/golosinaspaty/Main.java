
package golosinaspaty;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);     
        Inventario inventario = new Inventario();
        int opcion;

        do {            
            System.out.println("        GOLOSINAS PATY      ");
            System.out.println(" 1. Mostrar productos ");
            System.out.println(" 2. Buscar productos por codigo ");
            System.out.println(" 3. Buscar productos por nombre ");
            System.out.println(" 4. Consultar productos con bajo stock ");
            System.out.println(" 5. Actualizar precio ");
            System.out.println(" 6. Registrar reposicion de stock ");
            System.out.println(" 7. Registrar venta ");
            System.out.println(" 8. Registrar nuevo producto ");
            System.out.println(" 9. Consultar movimientos ");
            System.out.println("10. Consultar reposiciones por proveedor");
            System.out.println("11. Consultar movimiento neto de un producto");
            System.out.println("12. Calcular valor del inventario");
            System.out.println("13. Salir");
            System.out.println(" Seleccione una opcion ");

            try {
                opcion = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: debe ingresar un numero.");
                sc.nextLine();
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    inventario.mostrarProductos();
                    break;

                case 2:{
                    try {
                        System.out.println("Ingresar el codigo del producto");
                        String codigo = sc.next();
                        Producto pEncontrado = inventario.buscarProducto(codigo);
                        if (pEncontrado == null){
                            System.out.println("Producto no encontrado");
                        } else {
                            pEncontrado.mostrarDatos();
                        }
                    } catch (NoSuchElementException e) {
                        System.out.println("Error al ingresar el codigo del producto.");
                    }
                }
                    break;

                case 3:{
                    try {
                        System.out.println("Ingresar el nombre del producto");
                        String nombre = sc.next();
                        Producto pEncontrado = inventario.buscarPorNombre(nombre);
                        if (pEncontrado == null){
                            System.out.println("Producto no encontrado");
                        } else {
                            pEncontrado.mostrarDatos();
                        }    
                    } catch (NoSuchElementException e) {
                        System.out.println("Error al ingresar el nombre del producto.");
                    }
                }
                    break;

                case 4:
                    inventario.mostrarStockBajo();
                    break;

                case 5:{
                    try {
                        System.out.println("Ingresar el codigo del producto");
                        String codigo = sc.next();
                        System.out.println("Ingresar el nuevo precio del producto");
                        double nvPrecio = sc.nextDouble();
                        if (inventario.actualizarPrecio(codigo, nvPrecio)){
                            System.out.println("Precio actualizado");
                        } else {
                            System.out.println("El precio no fue actualizado");
                        }
                        inventario.mostrarProductos();
                    } catch (InputMismatchException e) {
                        System.out.println("Error: debe ingresar un precio numerico valido.");
                        sc.nextLine();
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error al actualizar el precio: " + e.getMessage());
                    }
                }
                    break;

                case 6:{
                    try {
                        System.out.println("Ingresar el codigo del producto");
                        String codigo = sc.next();
                        System.out.println("Ingresar la cantidad a reponer");
                        int cantidad = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Ingresar la fecha");
                        String fecha = sc.nextLine();
                        System.out.println("Ingresar el nombre del proveedor");
                        String proveedor = sc.nextLine();
                        if (inventario.registrarReposicion(codigo, cantidad, fecha, proveedor)){
                            System.out.println("Reposicion registrada");
                        } else {
                            System.out.println("No se pudo registrar la reposición");
                        }  
                    } catch (InputMismatchException e) {
                        System.out.println("Error: debe ingresar una cantidad numerica valida.");
                        sc.nextLine();
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error al registrar la reposicion: " + e.getMessage());
                    }
                }
                    break;

                case 7: {
                    try {
                        System.out.println("Ingresar el numero de venta");
                        int numVenta = sc.nextInt();

                        System.out.println("Ingresar la fecha de venta");
                        String fecha = sc.next();

                        Venta venta = new Venta(numVenta, fecha);
                        int agregar;

                        do {
                            System.out.println("Ingresar el codigo del producto");
                            String codigo = sc.next();

                            System.out.println("Ingresar la cantidad a vender");
                            int cantidad = sc.nextInt();

                            Producto pEncontrado = inventario.buscarProducto(codigo);

                            if (pEncontrado == null) {
                                System.out.println("El producto no fue encontrado");
                            } else if (cantidad <= 0) {
                                System.out.println("La cantidad debe ser mayor a cero");
                            } else {
                                venta.agregarDetalle(pEncontrado, cantidad);
                                System.out.println("Producto agregado a la venta");
                            }

                            System.out.println("¿Desea agregar otro producto?");
                            System.out.println("1. Si");
                            System.out.println("2. No");
                            agregar = sc.nextInt();

                        } while (agregar == 1);

                        if (venta.getDetalles().isEmpty()) {
                            System.out.println("La venta no contiene productos");
                            break;
                        }

                        if (venta.verificarDisponibilidad()) {
                            boolean descuentoCorrecto = true;

                            for (DetalleVenta detalle : venta.getDetalles()) {
                                if (!inventario.descontarExistencias(
                                        detalle.getProducto().getCodigo(),
                                        detalle.getCantidad(),
                                        fecha,
                                        numVenta)) {

                                    descuentoCorrecto = false;
                                    break;
                                }
                            }

                            if (descuentoCorrecto) {
                                System.out.println("Venta registrada");
                                venta.mostrarComprobante();
                            } else {
                                System.out.println("No se pudo completar el registro de la venta");
                            }

                        } else {
                            System.out.println("Stock insuficiente. Venta cancelada");
                        }

                    } catch (InputMismatchException e) {
                        System.out.println("Error: debe ingresar un valor numerico valido.");
                        sc.nextLine();
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error al registrar la venta: " + e.getMessage());
                    }
                }
                    break;

                case 8:
                    try {
                        System.out.println("Ingrese el codigo del producto:");
                        String codigo = sc.next();

                        if (inventario.buscarProducto(codigo) != null) {
                            System.out.println("Ya existe un producto con ese codigo");
                            break;
                        }
                        sc.nextLine();
                        System.out.println("Ingrese el nombre del producto:");
                        String nombre = sc.nextLine();

                        System.out.println("Ingrese el precio del producto:");
                        double precio = sc.nextDouble();

                        System.out.println("Ingrese el stock inicial:");
                        int stock = sc.nextInt();

                        System.out.println("Ingrese el ID de la categoria:");
                        int idCategoria = sc.nextInt();

                        sc.nextLine();

                        System.out.println("Ingrese el nombre de la categoria:");
                        String nombreCategoria = sc.nextLine();

                        Categoria categoria = new Categoria(idCategoria, nombreCategoria);

                        Producto producto = new Producto(
                            codigo, nombre, precio, stock, categoria
                        );

                        if (inventario.agregarProducto(producto)) {
                            System.out.println("Producto registrado");
                        } else {
                            System.out.println("No se pudo registrar el producto.");
                        }

                    } catch (InputMismatchException e) {
                        System.out.println("Error: debe ingresar un valor numerico valido.");
                        sc.nextLine();

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error al registrar el producto: " + e.getMessage());
                    }
                    break;

                case 9:
                    inventario.listarMovimientos();
                    break;

                case 10:
                    System.out.println("--- REPOSICIONES POR PROVEEDOR ---");
                    inventario.listarReposiciones();
                    break;

                case 11:{
                    try {
                        System.out.println("--- MOVIMIENTO NETO DE PRODUCTO ---");
                        System.out.print("Ingrese el codigo del producto: ");
                        String codigo = sc.next();

                        int movimientoNeto = inventario.calcularMovimientoNeto(codigo);

                        System.out.println("Movimiento neto: " + movimientoNeto);
                    } catch (NoSuchElementException e) {
                        System.out.println("Error al ingresar el codigo del producto.");
                    }
                }
                    break;

                case 12:
                    System.out.println("--- VALOR DEL INVENTARIO ---");
                    double valorTotal = inventario.calcularValorInventario();

                    System.out.printf("Valor total del inventario: S/ %.2f%n", valorTotal);
                    break;

                case 13:
                    System.out.println("Salio del sistema");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (opcion != 13);

    } 
}
