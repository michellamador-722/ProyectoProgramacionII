/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.util.ArrayList;

/**
 *
 * @author Michelle Amador
 */
public class Inventario {

   public static class Producto {
        private String codigo;
        private String nombre;
        private double precio;
        private String fechaCaducidad;

        public Producto(String codigo, String nombre, double precio, String fechaCaducidad) {
            this.codigo = codigo;
            this.nombre = nombre;
            this.precio = precio;
            this.fechaCaducidad = fechaCaducidad;
            
        }

        public String getCodigo() {
            return codigo; }
        public String getNombre() {
            return nombre; }
        public double getPrecio() {
            return precio; }

      public String getFechaCaducidad() {
           
    return fechaCaducidad;
      }
        
   } 

    private ArrayList<Producto> listaProductos;
   
    // Constructor inicializa la lista 
    public Inventario() {
        listaProductos = new ArrayList<>();
        
        
listaProductos.add(new Producto("001", "Leche Entera Sula 1L", 28.50, "01/05/2028"));
listaProductos.add(new Producto("002", "Leche Descremada La Pradera", 29.00, "15/06/2027"));
listaProductos.add(new Producto("003", "Cartón de Huevos Medianos (30u)", 115.00, "10/01/2027"));
listaProductos.add(new Producto("004", "Queso Fresco Lenca (libra)", 55.00, "28/12/2026"));
listaProductos.add(new Producto("005", "Mantequilla Crema (bote)", 32.00, "18/02/2027"));
listaProductos.add(new Producto("006", "Frijoles Rojos (libra)", 22.00, "15/11/2027"));
listaProductos.add(new Producto("007", "Arroz Blanco Frijolero (libra)", 14.50, "20/10/2027"));
listaProductos.add(new Producto("008", "Azúcar Morena (libra)", 13.00, "01/03/2028"));
listaProductos.add(new Producto("009", "Café Indio (250g)", 58.00, "12/09/2027"));
listaProductos.add(new Producto("010", "Aceite Vegetal Mazola 750ml", 65.00, "30/08/2027"));
listaProductos.add(new Producto("011", "Pasta Famosa Spaghetti 400g", 16.00, "25/04/2028"));
listaProductos.add(new Producto("012", "Salsa de Tomate Maggi 400g", 24.50, "14/07/2027"));
listaProductos.add(new Producto("013", "Harina de Maíz Maseca (libra)", 12.00, "05/09/2027"));
listaProductos.add(new Producto("014", "Harina de Trigo Famosa (libra)", 15.00, "19/08/2027"));
listaProductos.add(new Producto("015", "Avena Quaker (bolsa)", 38.00, "11/05/2027"));
listaProductos.add(new Producto("016", "Sal Yodada (libra)", 7.50, "01/01/2029"));
listaProductos.add(new Producto("017", "Atún en Agua Van Camp's", 27.00, "22/12/2028"));
listaProductos.add(new Producto("018", "Sardinas en Salsa de Tomate", 21.00, "18/10/2028"));
listaProductos.add(new Producto("019", "Consomé de Pollo Maggi (caja)", 18.00, "09/03/2028"));
listaProductos.add(new Producto("020", "Sopa Maggi de Res", 12.50, "17/02/2028"));
listaProductos.add(new Producto("021", "Pan de Sándwich Bimbo Blanco", 48.00, "24/12/2026"));
listaProductos.add(new Producto("022", "Tortillas de Harina (paquete)", 25.00, "04/01/2027"));
listaProductos.add(new Producto("023", "Cereal Corn Flakes Kellogg's", 78.00, "16/07/2027"));
listaProductos.add(new Producto("024", "Galletas Diana Duetto", 15.00, "28/05/2027"));
listaProductos.add(new Producto("025", "Galletas Pozuelo Marías", 18.00, "03/06/2027"));
listaProductos.add(new Producto("026", "Mayonesa Mccormick 400g", 54.00, "21/04/2027"));
listaProductos.add(new Producto("027", "Mostaza French's", 35.00, "14/08/2027"));
listaProductos.add(new Producto("028", "Jugo de Naranja Del Valle 1L", 36.00, "08/04/2027"));
listaProductos.add(new Producto("029", "Té Frío Lipton 1L", 32.00, "12/05/2027"));
listaProductos.add(new Producto("030", "Refresco Coca-Cola 3 Litros", 75.00, "29/06/2027"));
listaProductos.add(new Producto("031", "Refresco Pepsi 3 Litros", 70.00, "25/06/2027"));
listaProductos.add(new Producto("032", "Agua Purificada Salvavidas 1L", 15.00, "15/12/2027"));
listaProductos.add(new Producto("033", "Cerveza Barena (six pack)", 135.00, "10/09/2027"));
listaProductos.add(new Producto("034", "Papel Higiénico Scott (4 rollos)", 45.00, "N/A"));
listaProductos.add(new Producto("035", "Jabón de Baño Protex", 24.00, "15/01/2028"));
listaProductos.add(new Producto("036", "Pasta Dental Colgate 100ml", 39.00, "20/02/2028"));
listaProductos.add(new Producto("037", "Champú H&S 375ml", 110.00, "30/03/2028"));
listaProductos.add(new Producto("038", "Desodorante Gillette", 65.00, "12/04/2028"));
listaProductos.add(new Producto("039", "Jabón en Polvo Xedex 1kg", 52.00, "N/A"));
listaProductos.add(new Producto("040", "Suavizante de Telas Downy", 42.00, "N/A"));
listaProductos.add(new Producto("041", "Cloro Diana 1 Litro", 22.00, "01/12/2027"));
listaProductos.add(new Producto("042", "Lavaplatos líquido Axion", 28.00, "N/A"));
listaProductos.add(new Producto("043", "Servilletas de Papel Premier", 20.00, "N/A"));
listaProductos.add(new Producto("044", "Toallas Húmedas Huggies", 45.00, "18/07/2027"));
listaProductos.add(new Producto("045", "Pilas Duracell AA (par)", 50.00, "N/A"));
listaProductos.add(new Producto("046", "Foco LED 9W", 45.00, "N/A"));
listaProductos.add(new Producto("047", "Plátanos Maduros (unidad)", 5.00, "22/12/2026"));
listaProductos.add(new Producto("048", "Tomates (libra)", 18.00, "23/12/2026"));
listaProductos.add(new Producto("049", "Cebollas Amarillas (libra)", 16.00, "05/01/2027"));
listaProductos.add(new Producto("050", "Papas Blancas (libra)", 15.00, "10/01/2027"));

    }
    
    // 
public Producto buscarInteligente(String textoBusqueda) {
    textoBusqueda = textoBusqueda.toLowerCase().trim();
    for (Producto p : listaProductos) {
        if (p.getCodigo().equalsIgnoreCase(textoBusqueda) || 
            p.getNombre().toLowerCase().contains(textoBusqueda)) {
            return p; // Devuelve el producto encontrado
        }
    }
    return null;
}

    public void agregarProducto(Producto p) {
        listaProductos.add(p);
    }

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    public boolean modificarProducto(String codigo, String nuevoNombre, double nuevoPrecio) {
    for (int i = 0; i < listaProductos.size(); i++) {
        Producto p = listaProductos.get(i);
        if (p.getCodigo().equals(codigo)) {
            p.nombre = nuevoNombre;
            p.precio = nuevoPrecio;
            return true;
        }
    }
    return false;
}
    
    public boolean eliminarProducto(String codigo) {
    for (int i = 0; i < listaProductos.size(); i++) {
        Producto p = listaProductos.get(i);
        if (p.getCodigo().equals(codigo)) {
            listaProductos.remove(i);
            return true;
        }
    }
    return false;
}
    
    public Producto buscarProducto(String codigo) {
        for (Producto p : listaProductos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null; // No existe
    }
}
// Fin Class
