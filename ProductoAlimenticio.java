/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Michelle Amador
 */
public class ProductoAlimenticio extends Producto {
private String fechaCaducidad;

    // Constructor 
    public ProductoAlimenticio(String codigo, String nombre, double precio, String fechaCaducidad) {
        super(codigo, nombre, precio);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public double calcularPrecioConImpuesto() {
        return precio * 1.15;
    }

    // Getter para consultar la fecha de caducidad cuando haga falta
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }
   
    
}
