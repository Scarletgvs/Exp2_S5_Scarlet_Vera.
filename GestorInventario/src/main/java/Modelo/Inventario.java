
package Modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Inventario{
    private HashMap<String, Producto> productos;

    public Inventario() {
        productos = new HashMap<>();
    }
    public void agregarProducto(Producto producto) {
        productos.put(producto.getCodigo(), producto);
    }
    public boolean eliminarProducto(String codigo) {
        return productos.remove(codigo) != null;
    }
    public Producto buscarPorCodigo(String codigo) {
        return productos.get(codigo);
    }
    public List<Producto> buscarPorNombre(String nombre) {
        List<Producto> resultados = new ArrayList<>();
        for (Producto p : productos.values()) {
            if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                resultados.add(p);
            }
        }
        return resultados;
    }

    public void generarInforme() {
    System.out.println("    INFORME DE INVENTARIO   ");
    System.out.println("Fecha: " + java.time.LocalDate.now());
    System.out.println("Total productos: " + productos.size());
    System.out.println("----------------------------------------");    
    for (Producto p : productos.values()) {
        System.out.println(p.mostrarInfoProducto());
    }    
    double valorTotal = calcularValorTotalInventario();
    System.out.println("----------------------------------------");
    System.out.println("Valor total del inventario: $" + valorTotal);
}
public double calcularValorTotalInventario() {
    double total = 0;
    for (Producto p : productos.values()) {
        total += p.getPrecio() * p.getStock();
    }
    return total;
}
    public List<Producto> listarProductos() {
        return new ArrayList<>(productos.values());
    }
    public boolean existeProducto(String codigo) {
        return productos.containsKey(codigo);
    }
    public int cantidadProductos() {
        return productos.size();
    }
}