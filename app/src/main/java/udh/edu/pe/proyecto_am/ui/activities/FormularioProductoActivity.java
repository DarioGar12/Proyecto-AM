package udh.edu.pe.proyecto_am.ui.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import udh.edu.pe.proyecto_am.R;
import udh.edu.pe.proyecto_am.business.ProductoNegocio;
import udh.edu.pe.proyecto_am.data.DatosProductos;
import udh.edu.pe.proyecto_am.model.Producto;

public class FormularioProductoActivity extends AppCompatActivity {
    public static final String EXTRA_ID = "udh.edu.pe.proyecto_am.PRODUCTO_ID";
    private final ProductoNegocio negocio = new ProductoNegocio();
    private long idProducto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario_producto);

        EditText etNombre = findViewById(R.id.etNombre);
        EditText etCategoria = findViewById(R.id.etCategoria);
        EditText etPrecio = findViewById(R.id.etPrecio);
        EditText etCantidad = findViewById(R.id.etCantidad);
        Button btnGuardar = findViewById(R.id.btnGuardar);
        Button btnCancelar = findViewById(R.id.btnCancelar);

        idProducto = getIntent().getLongExtra(EXTRA_ID, 0);
        if (idProducto > 0) {
            Producto producto = DatosProductos.obtenerRepositorio(this).buscarPorId(idProducto);
            if (producto != null) {
                etNombre.setText(producto.getNombre());
                etCategoria.setText(producto.getCategoria());
                etPrecio.setText(String.valueOf(producto.getPrecio()));
                etCantidad.setText(String.valueOf(producto.getCantidad()));
                btnGuardar.setText("Actualizar");
            }
        }

        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String categoria = etCategoria.getText().toString().trim();
            String precioTexto = etPrecio.getText().toString().trim().replace(',', '.');
            String cantidadTexto = etCantidad.getText().toString().trim();
            String error = negocio.validar(nombre, categoria, precioTexto, cantidadTexto);
            if (error != null) {
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                Producto producto = negocio.crear(nombre, categoria, precioTexto, cantidadTexto);
                if (idProducto > 0) {
                    Producto actualizado = new Producto(
                            idProducto, producto.getNombre(), producto.getCategoria(),
                            producto.getPrecio(), producto.getCantidad());
                    if (!DatosProductos.obtenerRepositorio(this).actualizar(actualizado)) {
                        Toast.makeText(this, "No se pudo actualizar el producto",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Toast.makeText(this, "Producto actualizado", Toast.LENGTH_SHORT).show();
                } else {
                    if (DatosProductos.obtenerRepositorio(this).crear(producto) < 0) {
                        Toast.makeText(this, "No se pudo guardar el producto",
                                Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Toast.makeText(this, "Producto guardado", Toast.LENGTH_SHORT).show();
                }
                finish();
            } catch (IllegalArgumentException e) {
                Toast.makeText(this, e.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnCancelar.setOnClickListener(v -> finish());
    }
}