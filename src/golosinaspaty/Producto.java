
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
    public String getCodigo(){
        return codigo;
    }
    public void setCodigo(String codigo){
        if(codigo==null || codigo.trim().isEmpty()){
            throw new IllegalArgumentException("El codigo del producto no puede estar vacio");
        }
        this.codigo=codigo;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        if(nombre ==null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("el nombre del producto no puede estar vacio");
            
        }
        this.nombre=nombre;
    }
    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio){
        if(precio<0){
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precio=precio;
    }
    public int getStock(){
        return stock;
    }
    public void setStock(int stock){
        if(stock<0){
           throw new IllegalArgumentException("El stock no puede ser negativo");
            
        }
        this.stock=stock;
    }
    public void setCategoria(Categoria categoria){
        if(categoria==null){
            throw new IllegalArgumentException("El rpoducto debe tener una categoria");
        }
            this.categoria=categoria;
        }
        public boolean hayStock(int cantidad){
        return cantidad>0 && stock>= cantidad;
    }
       public boolean reducirStock(int cantidad){
        if(hayStock(cantidad)){
            stock=stock-cantidad;
            return true;
        }else{
            return false;
        }
       }
        public void aumentarStock(int cantidad){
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



