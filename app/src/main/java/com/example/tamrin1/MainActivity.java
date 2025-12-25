package com.example.tamrin1;

// MainActivity.java
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private NameAdapter adapter;
    private List<String> nameList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // داده‌های نمونه
        nameList = new ArrayList<>(Arrays.asList(
                "علی", "رضا", "مریم", "سارا", "امیر", "نگین", "حسین", "فاطمه"
        ));

        adapter = new NameAdapter(nameList);
        recyclerView.setAdapter(adapter);
    }
}