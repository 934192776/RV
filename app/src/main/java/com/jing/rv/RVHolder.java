package com.jing.rv;

import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.jing.rv.R;

public class RVHolder  extends RecyclerView.ViewHolder {
    TextView tvName, tvCapital, tvPopulation;
    public RVHolder(@NonNull View itemView) {
        super(itemView);
        tvName = itemView.findViewById(R.id.tv_c_name);
        tvCapital = itemView.findViewById(R.id.tv_capital);
        tvPopulation = itemView.findViewById(R.id.tv_population);

        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(itemView.getContext(),
                        tvName.getText() + " Clicked!",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}