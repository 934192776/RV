
package com.jing.rv;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.rv_main);
        System.out.println("RecyclerView: " + recyclerView);  // 打印日志

        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));

            // 创建国家数据列表
            List<Country> countries = new ArrayList<>();
            countries.add(new Country("Washington, D.C.", "United States", "335 Million"));
            countries.add(new Country("Ottawa", "Canada", "40 Million"));
            countries.add(new Country("London", "United Kingdom", "67 Million"));
            countries.add(new Country("Berlin", "Germany", "84 Million"));
            countries.add(new Country("Paris", "France", "68 Million"));
            countries.add(new Country("Rome", "Italy", "59 Million"));
            countries.add(new Country("Madrid", "Spain", "48 Million"));

            RVAdapter adapter = new RVAdapter(countries);
            recyclerView.setAdapter(adapter);
        } else {
            System.out.println("RecyclerView 是 null！请检查 activity_main.xml");
        }
    }
}