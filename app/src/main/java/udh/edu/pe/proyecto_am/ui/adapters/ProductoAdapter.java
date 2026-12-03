package udh.edu.pe.proyecto_am.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Locale;
import androidx.core.content.ContextCompat;
import udh.edu.pe.proyecto_am.R;
import udh.edu.pe.proyecto_am.model.Producto;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder> {

    public interface OnProductoClickListener {
        void onProductoClick(Producto producto);
    }

    private final ArrayList<Producto> listaProductos;
    private final OnProductoClickListener listener;

    public ProductoAdapter(
            ArrayList<Producto> listaProductos, OnProductoClickListener listener) {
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
    public void onBindViewHolder(@NonNull ProductoViewHolder holder, int position) {
        Producto producto = listaProductos.get(position);
        holder.tvNombre.setText(producto.getNombre());
        holder.tvCategoria.setText(producto.getCategoria());
        holder.tvPrecioCantidad.setText(String.format(Locale.getDefault(),
                "Precio: S/ %.2f | Stock: %d", producto.getPrecio(), producto.getCantidad()));
        String estado;
        int estadoColor;
        int fondoColor;
        if (producto.getCantidad() == 0) {
            estado = "Agotado";
            estadoColor = R.color.danger;
            fondoColor = R.color.stock_agotado_fondo;
        } else if (producto.getCantidad() <= 5) {
            estado = "Stock bajo";
            estadoColor = R.color.warning;
            fondoColor = R.color.stock_bajo_fondo;
        } else {
            estado = "Disponible";
            estadoColor = R.color.success;
            fondoColor = R.color.stock_disponible_fondo;
        }
        holder.tvEstadoStock.setText(estado);
        holder.tvEstadoStock.setTextColor(ContextCompat.getColor(holder.itemView.getContext(),
                estadoColor));
        holder.tvEstadoStock.setBackgroundColor(ContextCompat.getColor(
                holder.itemView.getContext(), fondoColor));
        holder.itemView.setOnClickListener(v -> listener.onProductoClick(producto));
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    public void actualizar(ArrayList<Producto> productos) {
        listaProductos.clear();
        listaProductos.addAll(productos);
        notifyDataSetChanged();
    }

    static class ProductoViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvNombre;
        private final TextView tvCategoria;
        private final TextView tvPrecioCantidad;
        private final TextView tvEstadoStock;

        ProductoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvPrecioCantidad = itemView.findViewById(R.id.tcPrecioCantidad);
            tvEstadoStock = itemView.findViewById(R.id.tvEstadoStock);
        }
    }
}
