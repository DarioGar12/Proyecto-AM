package udh.edu.pe.proyecto_am.model;

public class Producto {

    private long id;
    private String nombre;
    private String categoria;
    private double precio;
    private int cantidad;

    public Producto(String nombre, String categoria, double precio, int cantidad){
        this(0, nombre, categoria, precio, cantidad);
    }

    public Producto(long id, String nombre, String categoria, double precio, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }
}
