package udh.edu.pe.proyecto_am;

import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductosActivity extends AppCompatActivity {

    private ProductoAdapter adapter;
    private TextView tvVacio;
    private TextView tvResumenInventario;
    private final ProductoNegocio negocio = new ProductoNegocio();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_productos);

        tvVacio = findViewById(R.id.tvProductosVacio);
        tvResumenInventario = findViewById(R.id.tvResumenInventario);
        RecyclerView recyclerProductos = findViewById(R.id.recyclerProductos);
        recyclerProductos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductoAdapter(DatosProductos.obtenerProductos(this), producto -> {
            Intent intent = new Intent(this, DetalleProductoActivity.class);
            intent.putExtra(DetalleProductoActivity.EXTRA_ID, producto.getId());
            intent.putExtra(DetalleProductoActivity.EXTRA_NOMBRE, producto.getNombre());
            intent.putExtra(DetalleProductoActivity.EXTRA_CATEGORIA, producto.getCategoria());
            intent.putExtra(DetalleProductoActivity.EXTRA_PRECIO, producto.getPrecio());
            intent.putExtra(DetalleProductoActivity.EXTRA_CANTIDAD, producto.getCantidad());
            startActivity(intent);
        });
        recyclerProductos.setAdapter(adapter);

        Button btnAgregar = findViewById(R.id.btnAgregar);
        btnAgregar.setOnClickListener(v ->
                startActivity(new Intent(this, FormularioProductoActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            ArrayList<Producto> productos = DatosProductos.obtenerProductos(this);
            adapter.actualizar(productos);
            tvVacio.setVisibility(productos.isEmpty() ? View.VISIBLE : View.GONE);
            tvResumenInventario.setText(String.format(java.util.Locale.getDefault(),
                    "%d productos | %d disponibles | Valor: S/ %.2f",
                    productos.size(),
                    negocio.contarConStock(productos),
                    negocio.calcularValorInventario(productos)));
        }
    }
}