package com.jing.rv;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import com.jing.rv.R;
import com.jing.rv.RVHolder;

public class RVAdapter  extends RecyclerView.Adapter<RVHolder> {
    private final List<Country> countries;

    public RVAdapter(List<Country> countries) {
        this.countries = countries;
    }

    @NonNull
    @Override
    public RVHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.rv_item,parent,false);
        return new RVHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RVHolder holder, int position) {
        Country country = countries.get(position);
        holder.tvName.setText(country.getName());
        holder.tvCapital.setText(country.getCapital());
        holder.tvPopulation.setText(country.getPopulation());
    }

    @Override
    public int getItemCount() {
        return countries.size();
    }
}