
package Modelo;

public class Producto {
    private String codigo;
    private int stock;
    private String nombre;
    private String descripcion;
    private double precio;

    public Producto() {
    }
    public Producto(String codigo, String nombre, String descripcion, double precio, int stock) {
        this.codigo = codigo;
        this.stock = stock;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
    }
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }   
    public void actualizarPrecio(double nuevoPrecio) {
    this.precio = nuevoPrecio;
    System.out.println("Precio actualizado: $" + nuevoPrecio);
}
    public String mostrarInfoProducto() {
    return "ID producto: " + codigo + ", Nombre: " + nombre + 
           ", Descripción: " + descripcion + ", Precio: $" + precio + 
           ", Stock: " + stock;    
    }
    @Override
    public String toString() {
        return mostrarInfoProducto();
    }    
}
