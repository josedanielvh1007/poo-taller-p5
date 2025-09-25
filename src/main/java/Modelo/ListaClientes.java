/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import javax.swing.JOptionPane;

/**
 *
 * @author jose
 */

public class ListaClientes {
    private final int cantClientes;
    public Customer[] customers;
    private final int ingresosCineColombia;
    private final int ingresosRoyalFilms;
    private final int salaMasFacturada;

    public ListaClientes() {
        this.cantClientes = Integer.parseInt(JOptionPane.showInputDialog("Cantidad de clientes"));
        this.customers = new Customer[this.cantClientes];
               
        ingresarClientes();
        
        this.ingresosCineColombia = contarCineColombia();
        this.ingresosRoyalFilms = contarRoyalFilms();
        this.salaMasFacturada = calcSala();
    }
    
    private void ingresarClientes() {
        for (int i = 0; i < customers.length; i++) {
            int tipoFuncion;
            int promotora;
            int sala;
            int tarjetaDescuento;
            int cantBoletas;
            String nombre;
            
            do {
                tipoFuncion = Integer.parseInt(JOptionPane.showInputDialog("Tipo de función ( 0 para 35mm , 1 para 3D )"));
            } while (tipoFuncion != 0 && tipoFuncion != 1);
            
            do {
                promotora = Integer.parseInt(JOptionPane.showInputDialog("Promotora ( 0 para Cine Colombia , 1 para Royal Films )"));
            } while (promotora != 0 && promotora != 1);
                
            do {
                sala = Integer.parseInt(JOptionPane.showInputDialog("Sala ( 1 a 6 )"));
            } while (sala < 1 || sala > 6);
            
            do {
                tarjetaDescuento = Integer.parseInt(JOptionPane.showInputDialog("Tarjeta descuento ( 1 para sí , 0 para no )"));
            } while (tarjetaDescuento != 0 && tarjetaDescuento != 1);
            
            do {
                cantBoletas = Integer.parseInt(JOptionPane.showInputDialog("Cantidad de boletas"));
            } while (cantBoletas < 1);
            
            nombre = JOptionPane.showInputDialog("Nombre del cliente");
            
            switch (tarjetaDescuento) {
                case 0 -> customers[i] = new Customer(tipoFuncion, promotora, sala, false, cantBoletas, nombre);  // Customer(int tipoFuncion, int promotora, int sala, boolean tarjetaDescuento, int cantBoletas, String nombre)
                case 1 -> customers[i] = new Customer(tipoFuncion, promotora, sala, true, cantBoletas, nombre);
            }
        }
    }
    
    private int contarRoyalFilms() {
        int totalIngresos = 0;
        for (Customer cust : customers) {
            if (cust.getPromotora() == 1) {
                totalIngresos += cust.getCostoTotal();
            }
        }
        return totalIngresos;
    }
    
    private int contarCineColombia() {
        int totalIngresos = 0;
        for (Customer cust : customers) {
            if (cust.getPromotora() == 0) {
                totalIngresos += cust.getCostoTotal();
            }
        }
        return totalIngresos;
    }

    public int getCantClientes() {
        return cantClientes;
    }

    public int getIngresosCineColombia() {
        return ingresosCineColombia;
    }

    public int getIngresosRoyalFilms() {
        return ingresosRoyalFilms;
    }

    public int getSalaMasFacturada() {
        return salaMasFacturada;
    }
      
    private int calcSala() {
        int[] cantSalas = new int[6];

        for (Customer cust : customers) {
            int sala = cust.getSala();
            if (sala >= 1 && sala <= 6) {
                cantSalas[sala - 1]++;
            }
        }

        int salMax = 1; 
        int maxVentas = cantSalas[0];

        for (int i = 1; i < cantSalas.length; i++) {
            if (cantSalas[i] > maxVentas) {
                maxVentas = cantSalas[i];
                salMax = i + 1; 
            }
        }

        return salMax;
    }

    @Override
    public String toString() {
        return "Info : \n" +
                "Total clientes " + this.cantClientes + "\n" +
                "Total Royal Films : " + this.ingresosRoyalFilms + "\n" +
                "Total Cine Colombia : " + this.ingresosCineColombia + "\n" +
                "Sala más facturada : " + this.salaMasFacturada + "\n";
    }
}
