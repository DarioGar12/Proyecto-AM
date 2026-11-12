package udh.edu.pe.proyecto_am;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FormularioProductoActivity extends AppCompatActivity {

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

        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String categoria = etCategoria.getText().toString().trim();
            String precioTexto = etPrecio.getText().toString().trim().replace(',', '.');
            String cantidadTexto = etCantidad.getText().toString().trim();

            if (nombre.isEmpty() || categoria.isEmpty() || precioTexto.isEmpty()
                    || cantidadTexto.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double precio = Double.parseDouble(precioTexto);
                int cantidad = Integer.parseInt(cantidadTexto);
                if (!Double.isFinite(precio) || precio < 0 || cantidad < 0) {
                    Toast.makeText(this, "El precio y la cantidad deben ser validos",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                DatosProductos.agregarProducto(
                        new Producto(nombre, categoria, precio, cantidad));
                Toast.makeText(this, "Producto guardado", Toast.LENGTH_SHORT).show();
                finish();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Ingresa un precio y una cantidad validos",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnCancelar.setOnClickListener(v -> finish());
    }
}