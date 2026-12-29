package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<AndroidVersion> androidVersions;
    private AndroidVersionAdapter adapter;
    private boolean isSortedAlphabetically = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        Button btnSort = findViewById(R.id.btnSort);

        androidVersions = new ArrayList<>();
        androidVersions.add(new AndroidVersion(R.drawable.donut, "Donut", "1.6"));
        androidVersions.add(new AndroidVersion(R.drawable.eclair, "Éclair", "2.0-2.1"));
        androidVersions.add(new AndroidVersion(R.drawable.froyo, "Froyo", "2.2-2.2.3"));
        androidVersions.add(new AndroidVersion(R.drawable.gingerbread, "Gingerbread", "2.3-2.3.7"));
        androidVersions.add(new AndroidVersion(R.drawable.honeycomb, "Honeycomb", "3.0-3.2.6"));
        androidVersions.add(new AndroidVersion(R.drawable.ice_cream_sandwich, "Ice Cream Sandwich", "4.0-4.0.4"));
        androidVersions.add(new AndroidVersion(R.drawable.jelly_bean, "Jelly Bean", "4.1-4.3.1"));
        androidVersions.add(new AndroidVersion(R.drawable.kitkat, "KitKat", "4.4-4.4.4"));
        androidVersions.add(new AndroidVersion(R.drawable.lollipop, "Lollipop", "5.0-5.1.1"));
        androidVersions.add(new AndroidVersion(R.drawable.marshmallow, "Marshmallow", "6.0-6.0.1"));
        androidVersions.add(new AndroidVersion(R.drawable.nougat, "Nougat", "7.0-7.1.2"));
        androidVersions.add(new AndroidVersion(R.drawable.oreo, "Oreo", "8.0-8.1"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AndroidVersionAdapter(androidVersions);
        recyclerView.setAdapter(adapter);

        btnSort.setOnClickListener(v -> {
            if (!isSortedAlphabetically) {
                Collections.sort(androidVersions, Comparator.comparing(AndroidVersion::getCodeName));
                btnSort.setText("Sort (Z-A / Ver)");
                isSortedAlphabetically = true;
            } else {
                Collections.sort(androidVersions, (a, b) -> b.getVersion().compareTo(a.getVersion()));
                btnSort.setText("Sort (A-Z)");
                isSortedAlphabetically = false;
            }
            adapter.notifyDataSetChanged();
        });
    }
}