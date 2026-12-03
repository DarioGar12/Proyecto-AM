package udh.edu.pe.proyecto_am.business;

import udh.edu.pe.proyecto_am.model.Producto;

import java.util.ArrayList;

public class ProductoNegocio {
    private static final int STOCK_MAXIMO = 100000;
    private static final double PRECIO_MAXIMO = 1000000.0;

    public String validar(String nombre, String categoria, String precioTexto,
                          String cantidadTexto) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "Ingresa el nombre del producto";
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            return "Ingresa la categoria";
        }
        if (nombre.trim().length() < 2) {
            return "El nombre debe tener al menos 2 caracteres";
        }
        try {
            double precio = Double.parseDouble(precioTexto.replace(',', '.'));
            int cantidad = Integer.parseInt(cantidadTexto);
            if (!Double.isFinite(precio) || precio <= 0 || precio > PRECIO_MAXIMO) {
                return "El precio debe ser mayor a cero";
            }
            if (cantidad < 0 || cantidad > STOCK_MAXIMO) {
                return "La cantidad debe estar entre 0 y " + STOCK_MAXIMO;
            }
        } catch (NumberFormatException e) {
            return "Ingresa un precio y una cantidad validos";
        }
        return null;
    }

    public Producto crear(String nombre, String categoria, String precioTexto,
                          String cantidadTexto) {
        String error = validar(nombre, categoria, precioTexto, cantidadTexto);
        if (error != null) {
            throw new IllegalArgumentException(error);
        }
        return new Producto(
                nombre.trim(),
                categoria.trim(),
                Double.parseDouble(precioTexto.replace(',', '.')),
                Integer.parseInt(cantidadTexto));
    }

    public boolean tieneStock(Producto producto) {
        return producto != null && producto.getCantidad() > 0;
    }

    public int contarConStock(ArrayList<Producto> productos) {
        int disponibles = 0;
        if (productos != null) {
            for (Producto producto : productos) {
                if (tieneStock(producto)) {
                    disponibles++;
                }
            }
        }
        return disponibles;
    }

    public double calcularValorInventario(ArrayList<Producto> productos) {
        double valor = 0.0;
        if (productos != null) {
            for (Producto producto : productos) {
                if (producto != null) {
                    valor += producto.getPrecio() * producto.getCantidad();
                }
            }
        }
        return valor;
    }

    public String obtenerEstadoStock(Producto producto) {
        if (producto == null) {
            return "Sin datos";
        }
        if (producto.getCantidad() == 0) {
            return "Agotado";
        }
        if (producto.getCantidad() <= 5) {
            return "Stock bajo";
        }
        return "Disponible";
    }
}
