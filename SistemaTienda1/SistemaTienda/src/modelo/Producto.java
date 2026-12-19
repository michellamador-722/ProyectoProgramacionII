/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Michelle Amador
 */
public abstract class Producto implements Validable,Exportable {
  protected String codigo;
    protected String nombre;
    protected double precio;

    // Constructor 
    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // MétGetters
    public String getCodigo() { 
        return codigo; 
    }
    
    public String getNombre() { 
        return nombre; 
    }
    
    public double getPrecio() { 
        return precio; 
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
     public void setPrecio(double precio){
        this.precio = precio;
    }
    
    public abstract double calcularPrecioConImpuesto();
    
    @Override
    public boolean esValido(){
        return codigo != null && !codigo.isBlank()
            && nombre != null && !nombre.isBlank()
            && precio > 0;    
    }
    
    @Override
    public String exportarDatosCSV(){
        return codigo + "," + nombre + "," + precio;
    }
    
}
