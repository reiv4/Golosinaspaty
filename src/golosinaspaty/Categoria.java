package golosinaspaty;

public class Categoria implements Mostrable {
    private int idCategoria;
    private String nombre;
    
    public Categoria (int idCategoria, String nombre) {
        setIdCategoria(idCategoria);
        setNombre(nombre);
    }
    
    public int getIdCategoria() {
       return idCategoria;
    }
    
    public void setIdCategoria(int idCategoria){
        if (idCategoria <= 0) {
            throw new IllegalArgumentException("El id de la categoria debe ser mayor que cero");
        }
        this.idCategoria = idCategoria;    
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la categoria no puede estar vacio");
        }
        this.nombre = nombre;
    }
    
    @Override
    public void mostrarDatos() {
        System.out.printf("Categoria %d | Nombre: %s%n", idCategoria, nombre);
    }
    
}
