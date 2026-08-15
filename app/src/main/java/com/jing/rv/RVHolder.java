package com.jing.rv;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class RVHolder extends RecyclerView.ViewHolder {
    TextView tvName, tvCapital, tvPopulation;

    public RVHolder(@NonNull View itemView) {
        super(itemView);
        tvName = itemView.findViewById(R.id.tv_c_name);
        tvCapital = itemView.findViewById(R.id.tv_capital);
        tvPopulation = itemView.findViewById(R.id.tv_population);

        // 点击跳转到详情页
        itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(itemView.getContext(), DetailActivity.class);
                intent.putExtra("name", tvName.getText().toString());
                intent.putExtra("capital", tvCapital.getText().toString());
                intent.putExtra("population", tvPopulation.getText().toString());
                itemView.getContext().startActivity(intent);
            }
        });
    }
}