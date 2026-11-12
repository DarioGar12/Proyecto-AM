package udh.edu.pe.proyecto_am;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleProductoActivity extends AppCompatActivity {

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
        Button btnVolver = findViewById(R.id.btnVolver);

        tvNombre.setText(nombre);
        tvCategoria.setText("Categoria: " + categoria);
        tvPrecio.setText(String.format(java.util.Locale.getDefault(), "Precio: S/ %.2f",
                getIntent().getDoubleExtra(EXTRA_PRECIO, 0)));
        tvCantidad.setText("Stock: " + getIntent().getIntExtra(EXTRA_CANTIDAD, 0));
        btnVolver.setOnClickListener(v -> finish());
    }
}