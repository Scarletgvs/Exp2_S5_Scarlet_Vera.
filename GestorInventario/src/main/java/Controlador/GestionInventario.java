
package Controlador;

import Modelo.Inventario;
import Modelo.Producto;
import java.util.List;
import java.util.Scanner;

public class GestionInventario {
   private Inventario inventario;
    private Scanner scanner;

    public GestionInventario() {
        inventario = new Inventario();
        scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1 -> agregarProducto();
                case 2 -> eliminarProducto();
                case 3 -> buscarProductoPorNombre();
                case 4 -> listarProductos();
                case 5 -> generarInforme();
                case 6 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 6);
    }

    private void mostrarMenu() {
        System.out.println("    GESTIÓN DE INVENTARIO   ");
        System.out.println("1. Agregar producto");
        System.out.println("2. Eliminar producto");
        System.out.println("3. Buscar producto por nombre");
        System.out.println("4. Listar todos los productos");
        System.out.println("5. Generar informe");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void agregarProducto() {
        System.out.println("    AGREGAR PRODUCTO    ");
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        
        if (inventario.existeProducto(codigo)) {
            System.out.println("Error: Ya existe un producto con ese código.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine();
        System.out.print("Precio: ");
        double precio = scanner.nextDouble();
        System.out.print("Stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine();

        Producto producto = new Producto(codigo, nombre, descripcion, precio, stock);
        inventario.agregarProducto(producto);
        System.out.println("Producto agregado exitosamente.");
    }

    private void eliminarProducto() {
        System.out.println("    ELIMINAR PRODUCTO   ");
        System.out.print("Código del producto a eliminar: ");
        String codigo = scanner.nextLine();

        if (inventario.eliminarProducto(codigo)) {
            System.out.println("Producto eliminado exitosamente.");
        } else {
            System.out.println("Error: No se encontró un producto con ese código.");
        }
    }

    private void buscarProductoPorNombre() {
        System.out.println("    BUSCAR PRODUCTO POR NOMBRE  ");
        System.out.print("Ingrese el nombre a buscar: ");
        String nombre = scanner.nextLine();

        List<Producto> resultados = inventario.buscarPorNombre(nombre);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron productos con ese nombre.");
        } else {
            System.out.println("Resultados de la búsqueda:");
            for (Producto p : resultados) {
                System.out.println(p);
            }
        }
    }

    private void listarProductos() {
        System.out.println("    LISTADO DE PRODUCTOS    ");
        List<Producto> productos = inventario.listarProductos();
        
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            for (Producto p : productos) {
                System.out.println(p);
            }
            System.out.println("Total de productos: " + inventario.cantidadProductos());
        }
    }

    private void generarInforme() {
        System.out.println("    INFORME DE INVENTARIO   ");
        listarProductos();
    }

    public void cerrarScanner() {
        scanner.close();
    }
}
