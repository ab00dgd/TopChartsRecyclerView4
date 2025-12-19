package com.example.topchartsrecyclerview;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    TextView chipTopFree, chipCategories, chipNew;
    RecyclerView recyclerView;
    AppAdapter adapter;
    List<AppModel> appList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);

        chipTopFree = findViewById(R.id.chipTopFree);
        chipCategories = findViewById(R.id.chipCategories);
        chipNew = findViewById(R.id.chipNew);

        View.OnClickListener chipClick = v -> {
            chipTopFree.setBackgroundResource(R.drawable.chip_unselected);
            chipCategories.setBackgroundResource(R.drawable.chip_unselected);
            chipNew.setBackgroundResource(R.drawable.chip_unselected);

            chipTopFree.setTextColor(Color.BLACK);
            chipCategories.setTextColor(Color.BLACK);
            chipNew.setTextColor(Color.BLACK);

            v.setBackgroundResource(R.drawable.chip_selected);
            ((TextView) v).setTextColor(Color.parseColor("#1976D2"));
        };

        chipTopFree.setOnClickListener(chipClick);
        chipCategories.setOnClickListener(chipClick);
        chipNew.setOnClickListener(chipClick);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        appList = new ArrayList<>();
        appList.add(new AppModel(1, R.mipmap.ic_launcher, "Block Blast!", "Puzzle • Casual", "4.5★"));
        appList.add(new AppModel(2, R.mipmap.ic_launcher, "Vita Mahjong", "Board • Puzzle", "4.6★"));
        appList.add(new AppModel(3, R.mipmap.ic_launcher, "Jigsolitaire", "Puzzle", "4.3★"));
        appList.add(new AppModel(4, R.mipmap.ic_launcher, "Tile Explorer", "Match 3", "4.5★"));
        appList.add(new AppModel(5, R.mipmap.ic_launcher, "Water Match", "Casual", "4.7★"));

        adapter = new AppAdapter(appList);
        recyclerView.setAdapter(adapter);
    }
}
