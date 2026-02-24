package com.example.vacationscheduler.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vacationscheduler.R;
import com.example.vacationscheduler.entities.Excursion;
import java.util.List;

public class ExcursionAdapter extends RecyclerView.Adapter<ExcursionAdapter.ExcursionViewHolder> {
    private List<Excursion> excursions;
    private OnExcursionClickListener listener;

    public interface OnExcursionClickListener {
        void onExcursionClick(Excursion excursion);
    }

    public ExcursionAdapter(List<Excursion> excursions, OnExcursionClickListener listener) {
        this.excursions = excursions;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ExcursionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_excursion, parent, false);
        return new ExcursionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExcursionViewHolder holder, int position) {
        Excursion excursion = excursions.get(position);
        holder.bind(excursion, listener);
    }

    @Override
    public int getItemCount() {
        return excursions.size();
    }

    static class ExcursionViewHolder extends RecyclerView.ViewHolder {
        private TextView tvTitle, tvDate;

        ExcursionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_excursion_title);
            tvDate = itemView.findViewById(R.id.tv_excursion_date);
        }

        void bind(Excursion excursion, OnExcursionClickListener listener) {
            tvTitle.setText(excursion.getTitle());
            tvDate.setText(excursion.getDate());

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onExcursionClick(excursion);
                }
            });
        }
    }
}