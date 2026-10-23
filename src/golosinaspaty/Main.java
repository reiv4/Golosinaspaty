
package golosinaspaty;
import java.util.Scanner;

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
        System.out.println(" 6. Registrar reposición de stock ");
        System.out.println(" 7. Registrar venta ");
        System.out.println(" 8. Registrar nuevo producto ");
        System.out.println(" 9. Salir ");
        System.out.println(" Seleccione una opción ");
        opcion=sc.nextInt();
        
            switch (opcion) {
            case 1:
                inventario.mostrarProductos();
                break;
            case 2:{
                System.out.println("Ingresar el codigo del producto");
                String codigo=sc.next();
                Producto pEncontrado = inventario.buscarProducto(codigo);
                if (pEncontrado == null){
                   System.out.println("Producto no encontrado");
                } else {
                    pEncontrado.mostrarDatos();
                }
            }
                break;
            case 3:{
                System.out.println("Ingresar el nombre del producto");
                String nombre=sc.next();
                Producto pEncontrado = inventario.buscarProducto(nombre);
                if (pEncontrado == null){
                   System.out.println("Producto no encontrado");
                } else {
                    pEncontrado.mostrarDatos();
                }    
            }
                break;
            case 4:
                inventario.mostrarStockBajo();
            break;
            case 5:{
                System.out.println("Ingresar el codigo del producto");
                String codigo=sc.next();
                System.out.println("Ingresar el nuevo precio del producto");
                double nvPrecio=sc.nextDouble();
                if (inventario.actualizarPrecio(codigo, nvPrecio)){
                   System.out.println("Precio actualizado");
                } else {
                   System.out.println("El precio no fue actualizado");
                }
                inventario.mostrarProductos();
            }
                break;
            case 6:{
                System.out.println("Ingresar el codigo del producto");
                String codigo=sc.next();
                System.out.println("Ingresar la cantidad a reponer");
                int cantidad=sc.nextInt();
                if (inventario.registrarReposicion(codigo, cantidad)){
                   System.out.println("Reposición registrada");
                } else {
                   System.out.println("No se pudo registrar la reposición");
                }  
            }
                break;
            case 7:{
                System.out.println("Ingresar el numero de venta");
                int numVenta=sc.nextInt();
                System.out.println("Ingresar la fecha de venta");
                String fecha=sc.next();
                Venta venta = new Venta(numVenta, fecha);
                int agregar=0;
            do{
                System.out.println("Ingresar el codigo del producto");
                String codigo=sc.next();
                System.out.println("Ingresar la cantidad a reponer");
                int cantidad=sc.nextInt();
                Producto pEncontrado = inventario.buscarProducto(codigo);
                if (pEncontrado==null){
                    System.out.println("El producto no fue encontrado");
                } else if (!pEncontrado.hayStock(cantidad)) {
                    System.out.println("Cantidad invalida");
                }else{
                    DetalleVenta detalle = new DetalleVenta(pEncontrado,cantidad);
                    venta.agregarDetalle(detalle);
                    System.out.println("Producto agregado a la venta");
                }
                    System.out.println("¿Desea agregar otro producto?");                                    
                    System.out.println("1. Si");                                    
                    System.out.println("2. No"); 
                    agregar = sc.nextInt();
            } while (agregar==1);{
                if (venta.verificarDisponibilidad()) {
                    System.out.println("Los productos tienen stock suficiente");                   
                } else {
                    System.out.println("Stock insuficiente del producto");                    
                }
            }
            }
                break;
            case 8:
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
                break;

                 default:
                throw new AssertionError();
            }
           
        } while (opcion !=9);
      
    } 
        
}
