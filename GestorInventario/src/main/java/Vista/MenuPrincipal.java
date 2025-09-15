
package Vista;


public class MenuPrincipal {
    public static void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
    
    public static void mostrarError(String error) {
        System.err.println("Error: " + error);
    }
    
    public static void mostrarTitulo(String titulo) {
        System.out.println(" " + "=".repeat(50));
        System.out.println(titulo);
        System.out.println("=".repeat(50));
    }
}

