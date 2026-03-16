package com.example.domasnazadaca3;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;




public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    private int dessertsSold = 0;
    private int revenue = 0;
    private static final int DESSERT_PRICE = 5;

    private ImageView dessertImage;
    private TextView dessertsSoldText;
    private TextView revenueText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d(TAG, "onCreate Called");

        dessertImage = findViewById(R.id.dessert_image);
        dessertsSoldText = findViewById(R.id.desserts_sold);
        revenueText = findViewById(R.id.revenue);


        if (savedInstanceState != null) {
            dessertsSold = savedInstanceState.getInt("dessertsSold", 0);
            revenue = savedInstanceState.getInt("revenue", 0);
        }

        updateUI();



        dessertImage.setOnClickListener(v -> {
            dessertsSold++;
            revenue += DESSERT_PRICE;
            updateUI();
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);

        // Ова го прави копчето ВИДИВО СЕКОГАШ (дури и на мали екрани)
        MenuItem shareItem = menu.findItem(R.id.action_share);
        if (shareItem != null) {
            shareItem.setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS);
        }

        return true;
    }

    private void updateUI() {
        dessertsSoldText.setText("Desserts sold: " + dessertsSold);
        revenueText.setText("$" + revenue);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart Called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume Called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause Called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop Called");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart Called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy Called");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("dessertsSold", dessertsSold);
        outState.putInt("revenue", revenue);
        Log.d(TAG, "onSaveInstanceState Called");
    }

    // ==================== SHARE КОПЧЕ (ГОРЕН ДЕСЕН АГОЛ) ====================


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_share) {
            shareStats();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void shareStats() {
        String shareText = "I sold " + dessertsSold + " desserts for $" + revenue + "! 🍰";
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(intent, "Share via"));
        Log.d(TAG, "Share button clicked");
    }
}