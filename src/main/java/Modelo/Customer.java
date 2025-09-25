/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author jose
 */
public class Customer {
    private int tipoFuncion; // 0 para 35mm, 1 para 3D
    private int promotora; // 0 para Cine Colombia, 1 para Royal Films
    private int costoTotal;
    private int sala;
    private boolean tarjetaDescuento;
    private int cantBoletas;
    private String nombre;

    public Customer(int tipoFuncion, int promotora, int sala, boolean tarjetaDescuento, int cantBoletas, String nombre) {
        this.tipoFuncion = tipoFuncion;
        this.promotora = promotora;
        this.sala = sala;
        this.tarjetaDescuento = tarjetaDescuento;
        this.cantBoletas = cantBoletas;
        this.nombre = nombre;
        
        switch (this.tipoFuncion) { // Establece costo total de acuerdo con el tipo de sala y la promotora
            case 0 -> { 
                switch (this.promotora) {
                    case 0 -> this.costoTotal = 8000;
                    case 1 -> this.costoTotal = 6500;
                }
            }
                
            case 1 -> { 
                switch (this.promotora) {
                    case 0 -> this.costoTotal = 9500;
                    case 1 -> this.costoTotal = 8500;
                }
            }
        }
        
        if (this.tarjetaDescuento == true) { // Si tiene se aplica descuento del 10%
            this.costoTotal *= 0.9;
        }
        
        this.costoTotal *= this.cantBoletas;
    }

    public int getTipoFuncion() {
        return tipoFuncion;
    }

    public int getPromotora() {
        return promotora;
    }

    public int getCostoTotal() {
        return costoTotal;
    }
    
    public int getSala() {
        return sala;
    }

    public int getCantBoletas() {
        return cantBoletas;
    }

    public String getNombre() {
        return nombre;
    }
    
    @Override
    public String toString() {
        String promotoraTemp = "void";
        String tipoFuncionTemp = "void";
        
        if (this.promotora == 0) { 
            promotoraTemp = "Cine Colombia"; 
        } else if (this.promotora == 1) { 
            promotoraTemp = "Royal Films"; 
        }
        
        if (this.tipoFuncion == 0) { tipoFuncionTemp = "35mm"; }
        else if (this.tipoFuncion == 1) { tipoFuncionTemp = "3D"; }
        
        return "Nombre : " + this.nombre + "\n" +
                "Promotora : " + promotoraTemp + "\n" +
                "Tipo de función : " + tipoFuncionTemp + "\n" +
                "Cantidad de boletas : " + this.cantBoletas + "\n" +
                "Tarjeta de descuento : " + this.tarjetaDescuento;
    }
    
}
