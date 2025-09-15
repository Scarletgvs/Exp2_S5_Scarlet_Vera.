

package com.mycompany.gestorinventario;

import Controlador.GestionInventario;


public class GestorInventario {

    public static void main(String[] args) {
        GestionInventario controller = new GestionInventario();
        
        try {
            controller.iniciar();
        } finally {
            controller.cerrarScanner();
        }
    }
}
