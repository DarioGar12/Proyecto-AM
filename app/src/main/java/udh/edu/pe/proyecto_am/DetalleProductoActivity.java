package udh.edu.pe.proyecto_am;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class DetalleProductoActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "udh.edu.pe.proyecto_am.PRODUCTO_ID";
    public static final String EXTRA_NOMBRE = "udh.edu.pe.proyecto_am.NOMBRE";
    public static final String EXTRA_CATEGORIA = "udh.edu.pe.proyecto_am.CATEGORIA";
    public static final String EXTRA_PRECIO = "udh.edu.pe.proyecto_am.PRECIO";
    public static final String EXTRA_CANTIDAD = "udh.edu.pe.proyecto_am.CANTIDAD";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_producto);

        String nombre = getIntent().getStringExtra(EXTRA_NOMBRE);
        String categoria = getIntent().getStringExtra(EXTRA_CATEGORIA);
        if (nombre == null || categoria == null || !getIntent().hasExtra(EXTRA_PRECIO)
                || !getIntent().hasExtra(EXTRA_CANTIDAD)) {
            finish();
            return;
        }

        TextView tvNombre = findViewById(R.id.tvDetalleNombre);
        TextView tvCategoria = findViewById(R.id.tvDetalleCategoria);
        TextView tvPrecio = findViewById(R.id.DetallePrecio);
        TextView tvCantidad = findViewById(R.id.DetalleCantidad);
        TextView tvEstadoStock = findViewById(R.id.tvEstadoStock);
        TextView tvValorProducto = findViewById(R.id.tvValorProducto);
        Button btnVolver = findViewById(R.id.btnVolver);
        Button btnEditar = findViewById(R.id.btnEditar);
        Button btnEliminar = findViewById(R.id.btnEliminar);
        long id = getIntent().getLongExtra(EXTRA_ID, 0);

        tvNombre.setText(nombre);
        tvCategoria.setText("Categoria: " + categoria);
        tvPrecio.setText(String.format(java.util.Locale.getDefault(), "Precio: S/ %.2f",
                getIntent().getDoubleExtra(EXTRA_PRECIO, 0)));
        tvCantidad.setText("Stock: " + getIntent().getIntExtra(EXTRA_CANTIDAD, 0));
        Producto producto = new Producto(
                id,
                nombre,
                categoria,
                getIntent().getDoubleExtra(EXTRA_PRECIO, 0),
                getIntent().getIntExtra(EXTRA_CANTIDAD, 0));
        ProductoNegocio negocio = new ProductoNegocio();
        tvEstadoStock.setText("Estado: " + negocio.obtenerEstadoStock(producto));
        ArrayList<Producto> productoUnico = new ArrayList<>();
        productoUnico.add(producto);
        tvValorProducto.setText(String.format(java.util.Locale.getDefault(),
                "Valor en inventario: S/ %.2f",
                negocio.calcularValorInventario(productoUnico)));
        btnVolver.setOnClickListener(v -> finish());
        btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(this, FormularioProductoActivity.class);
            intent.putExtra(FormularioProductoActivity.EXTRA_ID, id);
            startActivity(intent);
        });
        btnEliminar.setOnClickListener(v -> new android.app.AlertDialog.Builder(this)
                .setTitle("Eliminar producto")
                .setMessage("¿Quieres eliminar " + nombre + "?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    if (DatosProductos.obtenerRepositorio(this).eliminar(id)) {
                        finish();
                    } else {
                        android.widget.Toast.makeText(this, "No se pudo eliminar el producto",
                                android.widget.Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show());
    }
}