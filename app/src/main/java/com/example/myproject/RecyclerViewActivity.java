package com.example.myproject;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecyclerViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<String> songs = new ArrayList<>();
        songs.add("Shape of You - Ed Sheeran");
        songs.add("Blinding Lights - The Weeknd");
        songs.add("Levitating - Dua Lipa");
        songs.add("Houdini - Dua Lipa");

        SimpleSongAdapter adapter = new SimpleSongAdapter(songs);
        recyclerView.setAdapter(adapter);
    }
}