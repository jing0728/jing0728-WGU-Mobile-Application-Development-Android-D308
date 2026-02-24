package com.example.vacationscheduler.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vacationscheduler.R;
import com.example.vacationscheduler.entities.Vacation;
import java.util.List;

public class VacationAdapter extends RecyclerView.Adapter<VacationAdapter.VacationViewHolder> {
    private List<Vacation> vacations;
    private OnVacationClickListener listener;

    public interface OnVacationClickListener {
        void onVacationClick(Vacation vacation);
    }

    public VacationAdapter(List<Vacation> vacations, OnVacationClickListener listener) {
        this.vacations = vacations;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VacationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_vacation, parent, false);
        return new VacationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VacationViewHolder holder, int position) {
        Vacation vacation = vacations.get(position);
        holder.bind(vacation, listener);
    }

    @Override
    public int getItemCount() {
        return vacations.size();
    }

    static class VacationViewHolder extends RecyclerView.ViewHolder {
        private TextView tvTitle, tvHotel, tvDates;

        VacationViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_vacation_title);
            tvHotel = itemView.findViewById(R.id.tv_vacation_hotel);
            tvDates = itemView.findViewById(R.id.tv_vacation_dates);
        }

        void bind(Vacation vacation, OnVacationClickListener listener) {
            tvTitle.setText(vacation.getTitle());
            tvHotel.setText(vacation.getHotel());
            tvDates.setText(vacation.getStartDate() + " - " + vacation.getEndDate());

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onVacationClick(vacation);
                }
            });
        }
    }
}