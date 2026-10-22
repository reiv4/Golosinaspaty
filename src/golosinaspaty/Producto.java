
package golosinaspaty;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    private Categoria categoria;
   
    
    public Producto(String codigo,String nombre,double precio,int stock,Categoria categoria ){
      setCodigo(codigo);
      setNombre(nombre);
      setPrecio(precio);
      setStock(stock);
      setCategoria(categoria);  
}
    Public String getCodigo(){
        return codigo;
    }
    Public void setCodigo(String codigo){
        if(codigo==null || codigo.trim().isEmpty()){
            throw new IlegalArguemntException("El codigo del producto no puede estar vacio");
        }
        this.codigo=codigo;
    }
    Public String getNombre(){
        return nombre;
    }
    Public void setNombre(String nombre){
        if(nombre ==null || nombre.trim().isEmpty()){
            throw IlegalArgumentException("el nombre del producto no puede estar vacio");
            
        }
        this.nombre=nombre;
    }
    Public double getPrecio(){
        return precio;
    }
    Public void setPrecio(double precio){
        if(precio<0){
            throw new IlegalArgumentException("El precio no puede ser negativo")
        }
        this.precio=precio;
    }
    Public int getStock(){
        return stock;
    }
    Public void setStock(int stock){
        if(stock<0){
            throw new IlegalArgumentException("El stock no puede ser negativo");
            
        }
        this.stock=stock;
    }
    Public void setCategoria(Categoria categoria){
        if(categoria==null){
            throw new IlegalArgumentException("El rpoducto debe tener una categoria");
            this.categoria=categoria;
        }
        Public boolean hayStock(int cantidad){
        return cantidad>0 && stock>= cantidad;
    }
       Public boolean reducirStock(int cantidad){
        if(hayStock(cantidad)){
            stock=stock-cantidad;
            return true;
        }else{
            return false;
        }
        Public void aumentarStocl(int cantidad){
           if(cantidad<=0){
               throw new IllegalArgumentException( "La cantidad debe ser mayor que cero");
           }
           stock=stock+cantidad;
       }
            public void mostrarDatos() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.printf("Precio: S/ %.2f%n", precio);
        System.out.println("Stock: " + stock);
        System.out.println("ID de categoria: "
                           + categoria.getCategoria());
        System.out.println("Categoria: "
                           + categoria.getNombre());
    }
    }
    }
}



