/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Michelle Amador
 */
public class ProductoLimpieza extends Producto {
    private String tipoUso;

    public ProductoLimpieza(String codigo, String nombre, double precio, String tipoUso) {
        super(codigo, nombre, precio);
        this.tipoUso = tipoUso;
    }

   
    @Override
    public double calcularPrecioConImpuesto() {
        return precio * 1.15;
    }

    public String getTipoUso() {
        return tipoUso;
    }
    
}
