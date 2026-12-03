package udh.edu.pe.proyecto_am.ui.activities;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import com.google.android.material.card.MaterialCardView;
import udh.edu.pe.proyecto_am.R;
import udh.edu.pe.proyecto_am.business.ProductoNegocio;
import udh.edu.pe.proyecto_am.data.DatosProductos;
import udh.edu.pe.proyecto_am.model.Producto;

public class DetalleProductoActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "udh.edu.pe.proyecto_am.PRODUCTO_ID";
    private TextView tvNombre;
    private TextView tvCategoria;
    private TextView tvPrecio;
    private TextView tvCantidad;
    private TextView tvEstadoStock;
    private TextView tvValorProducto;
    private MaterialCardView cardEstadoStock;
    private MaterialCardView cardValorProducto;
    private long id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_producto);

        id = getIntent().getLongExtra(EXTRA_ID, 0);
        if (id <= 0) {
            finish();
            return;
        }

        tvNombre = findViewById(R.id.tvDetalleNombre);
        tvCategoria = findViewById(R.id.tvDetalleCategoria);
        tvPrecio = findViewById(R.id.DetallePrecio);
        tvCantidad = findViewById(R.id.DetalleCantidad);
        tvEstadoStock = findViewById(R.id.tvEstadoStock);
        tvValorProducto = findViewById(R.id.tvValorProducto);
        cardEstadoStock = findViewById(R.id.cardEstadoStock);
        cardValorProducto = findViewById(R.id.cardValorProducto);
        Button btnVolver = findViewById(R.id.btnVolver);
        Button btnEditar = findViewById(R.id.btnEditar);
        Button btnEliminar = findViewById(R.id.btnEliminar);
        mostrarProducto();
        btnVolver.setOnClickListener(v -> finish());
        btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(this, FormularioProductoActivity.class);
            intent.putExtra(FormularioProductoActivity.EXTRA_ID, id);
            startActivity(intent);
        });
        btnEliminar.setOnClickListener(v -> new android.app.AlertDialog.Builder(this)
                .setTitle("Eliminar producto")
                .setMessage("¿Quieres eliminar " + tvNombre.getText() + "?")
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

    @Override
    protected void onResume() {
        super.onResume();
        if (id > 0) {
            mostrarProducto();
        }
    }

    private void mostrarProducto() {
        Producto producto = DatosProductos.obtenerRepositorio(this).buscarPorId(id);
        if (producto == null) {
            finish();
            return;
        }

        tvNombre.setText(producto.getNombre());
        tvCategoria.setText("Categoría: " + producto.getCategoria());
        tvPrecio.setText(String.format(java.util.Locale.getDefault(), "Precio: S/ %.2f",
                producto.getPrecio()));
        tvCantidad.setText("Stock: " + producto.getCantidad());
        ProductoNegocio negocio = new ProductoNegocio();
        String estadoStock = negocio.obtenerEstadoStock(producto);
        tvEstadoStock.setText("Estado: " + estadoStock);
        int estadoColor;
        if ("Agotado".equals(estadoStock)) {
            estadoColor = ContextCompat.getColor(this, R.color.danger);
        } else if ("Stock bajo".equals(estadoStock)) {
            estadoColor = ContextCompat.getColor(this, R.color.warning);
        } else {
            estadoColor = ContextCompat.getColor(this, R.color.success);
        }
        tvEstadoStock.setTextColor(estadoColor);
        cardEstadoStock.setCardBackgroundColor(
                ContextCompat.getColor(this, R.color.card_background));
        ArrayList<Producto> productoUnico = new ArrayList<>();
        productoUnico.add(producto);
        double valorInventario = negocio.calcularValorInventario(productoUnico);
        tvValorProducto.setText(String.format(java.util.Locale.getDefault(),
                "Valor en inventario: S/ %.2f",
                valorInventario));
        tvValorProducto.setTextColor(valorInventario <= 0
                ? ContextCompat.getColor(this, R.color.danger)
                : ContextCompat.getColor(this, R.color.blue_primary));
        cardValorProducto.setCardBackgroundColor(
                ContextCompat.getColor(this, R.color.card_background));
    }
}