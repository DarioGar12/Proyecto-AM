package udh.edu.pe.proyecto_am.ui.activities;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import udh.edu.pe.proyecto_am.R;
import udh.edu.pe.proyecto_am.business.ProductoNegocio;
import udh.edu.pe.proyecto_am.data.DatosProductos;
import udh.edu.pe.proyecto_am.model.Producto;

import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnVerProductos = findViewById(R.id.btnVerProductos);
        Button btnAgregarProducto = findViewById(R.id.btnAgregarProducto);

        btnVerProductos.setOnClickListener(v ->
                startActivity(new Intent(this, ProductosActivity.class)));
        btnAgregarProducto.setOnClickListener(v ->
                startActivity(new Intent(this, FormularioProductoActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        ArrayList<Producto> productos = DatosProductos.obtenerProductos(this);
        ProductoNegocio negocio = new ProductoNegocio();

        TextView tvProductos = findViewById(R.id.tvResumenProductos);
        TextView tvDisponibles = findViewById(R.id.tvResumenDisponibles);
        TextView tvValor = findViewById(R.id.tvResumenValor);

        tvProductos.setText(String.valueOf(productos.size()));
        tvDisponibles.setText(String.valueOf(negocio.contarConStock(productos)));
        tvValor.setText(String.format(Locale.getDefault(), "S/ %.2f",
                negocio.calcularValorInventario(productos)));
    }
}