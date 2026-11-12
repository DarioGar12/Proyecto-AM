package udh.edu.pe.proyecto_am;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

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
}