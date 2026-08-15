package com.jing.rv;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private TextView tvName, tvCapital, tvPopulation;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvName = findViewById(R.id.tv_detail_name);
        tvCapital = findViewById(R.id.tv_detail_capital);
        tvPopulation = findViewById(R.id.tv_detail_population);
        btnBack = findViewById(R.id.btn_back);

        // 获取传入的数据
        String name = getIntent().getStringExtra("name");
        String capital = getIntent().getStringExtra("capital");
        String population = getIntent().getStringExtra("population");

        tvName.setText(name);
        tvCapital.setText("Capital: " + capital);
        tvPopulation.setText("Population: " + population);

        btnBack.setOnClickListener(v -> {
            finish();
        });
    }
}