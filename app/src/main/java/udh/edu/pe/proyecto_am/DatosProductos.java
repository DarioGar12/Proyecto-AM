package udh.edu.pe.proyecto_am;

import android.content.Context;

import java.util.ArrayList;

public class DatosProductos {
    private static ProductosRepository repository;

    public static ArrayList<Producto> obtenerProductos(Context context) {
        return obtenerRepositorio(context).listar();
    }

    public static ProductosRepository obtenerRepositorio(Context context) {
        if (repository == null) {
            repository = new ProductosRepository(context);
        }
        return repository;
    }
}
