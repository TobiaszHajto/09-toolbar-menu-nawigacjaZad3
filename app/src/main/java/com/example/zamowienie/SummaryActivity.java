package com.example.zamowienie;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        String order = getIntent().getStringExtra("order");
        if (order == null || order.trim().isEmpty()) {
            order = "brak danych";
        }

        // Tytuł paska zależy od danych przekazanych z pierwszego ekranu.
        setTitle(getString(R.string.title_order, order));

        TextView tvSummary = findViewById(R.id.tvSummary);
        tvSummary.setText(getString(R.string.summary_text, order));
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}