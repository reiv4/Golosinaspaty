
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
}



