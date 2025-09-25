/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;
import Modelo.ListaClientes;
import javax.swing.JOptionPane;

/**
 *
 * @author jose
 */

public class Main {
    
    private static ListaClientes listado;

    public static void main(String[] args) {
        int option;
        
        do {
            option = Integer.parseInt(JOptionPane.showInputDialog("""
                                                                  Menu : 
                                                                  1. Crear listado.
                                                                  2. Mostrar información.
                                                                  0. Salir."""));
            
            switch (option) {
                case 0 -> JOptionPane.showMessageDialog(null, "Saliendo...");
                case 1 -> crearListado();
                case 2 -> mostrarListado();
                default -> JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        } while (option != 0);
    }
    
    private static void crearListado(){
        listado = new ListaClientes(); 
    }
    
    private static void mostrarListado() {
        if (listado == null) {
            JOptionPane.showMessageDialog(null, "Primero debes crear el listado.");
        } else {
            JOptionPane.showMessageDialog(null, listado.toString());
        }
    }
}
