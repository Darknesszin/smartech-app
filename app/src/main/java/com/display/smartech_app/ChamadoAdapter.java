package com.display.smartech_app;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ChamadoAdapter extends RecyclerView.Adapter<ChamadoAdapter.ChamadoViewHolder> {

    private List<Chamado> chamados;
    private Context context;

    public ChamadoAdapter(List<Chamado> chamados) {
        this.chamados = chamados;
    }

    @NonNull
    @Override
    public ChamadoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_chamado, parent, false);
        return new ChamadoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChamadoViewHolder holder, int position) {
        Chamado chamado = chamados.get(position);
        holder.tvTitulo.setText(chamado.getTitulo());
        holder.tvPrioridade.setText(chamado.getPrioridade());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetalheChamadoActivity.class);
            intent.putExtra("PROBLEMA", chamado.getTitulo());
            intent.putExtra("PRIORIDADE", chamado.getPrioridade());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return chamados.size();
    }

    public static class ChamadoViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvPrioridade;

        public ChamadoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTituloChamado);
            tvPrioridade = itemView.findViewById(R.id.tvPrioridadeChamado);
        }
    }
}
