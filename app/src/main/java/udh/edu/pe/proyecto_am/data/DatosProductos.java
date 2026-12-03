package udh.edu.pe.proyecto_am.data;

import android.content.Context;

import java.util.ArrayList;
import udh.edu.pe.proyecto_am.model.Producto;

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
