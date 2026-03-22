package com.recetafacil.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.recetafacil.R;
import com.recetafacil.models.Receta;
import com.squareup.picasso.Picasso;

import java.util.List;

public class RecetaAdapter extends RecyclerView.Adapter<RecetaAdapter.ViewHolder> {

    private final List<Receta> recetas;
    private final Context context;

    public interface OnRecetaClickListener {
        void onRecetaClick(Receta receta);
    }

    private OnRecetaClickListener listener;

    public RecetaAdapter(Context context, List<Receta> recetas) {
        this.context = context;
        this.recetas = recetas;
    }

    public void setOnRecetaClickListener(OnRecetaClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Receta receta = recetas.get(position);

        holder.tvNombre.setText(receta.getNombre());
        holder.tvDescripcion.setText(receta.getDescripcion());

        String info = "⏱ " + receta.getTiempo() + "  •  " + receta.getDificultad();
        holder.tvInfo.setText(info);

        Picasso.get()
                .load(receta.getImageUrl())
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_error)
                .fit()
                .centerCrop()
                .into(holder.ivImagen);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRecetaClick(receta);
            }
        });
    }

    @Override
    public int getItemCount() {
        return recetas.size();
    }

    public void actualizarLista(List<Receta> nuevaLista) {
        recetas.clear();
        recetas.addAll(nuevaLista);
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImagen;
        TextView tvNombre, tvDescripcion, tvInfo;

        ViewHolder(View itemView) {
            super(itemView);
            ivImagen      = itemView.findViewById(R.id.iv_imagen);
            tvNombre      = itemView.findViewById(R.id.tv_nombre);
            tvDescripcion = itemView.findViewById(R.id.tv_descripcion);
            tvInfo        = itemView.findViewById(R.id.tv_precio);
        }
    }
}
