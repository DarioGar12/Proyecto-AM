package udh.edu.pe.proyecto_am;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Properties;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {

    public interface
    onProductoClickListener {
        void onProductoClick(Producto producto);
    }

    private ArrayList<Producto> listaProductos;
    private onProductoClickListener listener;

    public ProductoAdapter(
            ArrayList<Producto> listaProductos, View.OnClickListener listener){
        this.listaProductos = listaProductos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProductoViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {
        View vista =
                LayoutInflater.from(parent.getContext()).inflate(R.layout.item_producto, parent, false);
        return new ProductoViewHolder(vista);
        }
        @Override
    public void onBindViewHolder(
            @NonNull ProductoViewHolder
            holder, int position)

}
