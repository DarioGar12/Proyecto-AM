package udh.edu.pe.proyecto_am;

import java.util.ArrayList;

public class DatosProductos {

    private static final
    ArrayList<Producto> productos =
            new ArrayList<>();

    static {
        productos.add(new Producto("Arroz","Abarrotes",4.50,20));
        productos.add(new Producto("Azucar","Abarrotes",3.80,15));
        productos.add(new Producto("Leche","Lacteos",4.20,30));
        productos.add(new Producto("Aceite","Abarrotes",9.50,12));
        productos.add(new Producto("Galletas","Snacks",2.50,25));
    }

    public static ArrayList<Producto>
    obtenerProductos() {
        return productos;
    }

    public static void
    agregarProducto(Producto producto) {
        productos.add(producto);
    }
}
