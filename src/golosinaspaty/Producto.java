
package golosinaspaty;
// implementa mostrable y caculable, para mostrar los datos y calcular el valor de las unidades en stock
public class Producto implements Mostrable, Calculable{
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
            throw new IllegalArgumentException("El nombre del producto no puede estar vacio");
            
        }
        this.nombre=nombre;
    }
    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio){
        if(precio<=0){
            throw new IllegalArgumentException("El precio no puede ser negativo o igual a 0");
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
            throw new IllegalArgumentException("El producto debe tener una categoria");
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
           throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        stock=stock+cantidad;
    }
    @Override
    public void mostrarDatos() {
       System.out.println("Codigo: " + codigo);
       System.out.println("Nombre: " + nombre);
       System.out.printf("Precio: S/ %.2f%n", precio);
       System.out.println("Stock: " + stock);
       System.out.println("ID de categoria: " + categoria.getIdCategoria());
       System.out.println("Categoria: " + categoria.getNombre());
    }
// calcular el valor de las unidades que hay en el stock
    @Override
    public double calcularImporte() {
       return precio*stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }
    
}
