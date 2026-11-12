package udh.edu.pe.proyecto_am;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class ProductosActivity extends AppCompatActivity {

    private ProductoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_productos);

        RecyclerView recyclerProductos = findViewById(R.id.recyclerProductos);
        recyclerProductos.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductoAdapter(DatosProductos.obtenerProductos(), producto -> {
            Intent intent = new Intent(this, DetalleProductoActivity.class);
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
            adapter.notifyDataSetChanged();
        }
    }
}