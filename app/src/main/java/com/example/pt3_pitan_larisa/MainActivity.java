package com.example.pt3_pitan_larisa;
import android.widget.Button;
import android.widget.TextView;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private int cCreate = 0, cStart = 0, cRestart = 0, cResume = 0, cPause = 0, cStop = 0, cDestroy = 0;

    private TextView tvCreate, tvStart, tvRestart, tvPause, tvStop, tvDestroy;
    private Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        tvCreate = findViewById(R.id._OnCreate);
        tvStart = findViewById(R.id._OnStart);
        tvRestart = findViewById(R.id._OnRestart);
        tvPause = findViewById(R.id._OnPause);
        tvStop = findViewById(R.id._OnStop);
        tvDestroy = findViewById(R.id._OnDestroy);
        btnReset = findViewById(R.id.btnReset);


        cCreate++;
        updateTvCreate();


        btnReset.setOnClickListener(v -> {
            cCreate = cStart = cRestart = cResume = cPause = cStop = cDestroy = 0;
            updateAll();
            Toast.makeText(this, "Contadores reiniciados", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        cStart++;
        tvStart.setText("onStart() se ha ejecutado " + cStart + " vez/veces");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        cRestart++;
        tvRestart.setText("onRestart() se ha ejecutado " + cRestart + " vez/veces");
    }

    @Override
    protected void onResume() {
        super.onResume();
        cResume++;
        updateTvCreate();
    }

    @Override
    protected void onPause() {
        super.onPause();
        cPause++;
        tvPause.setText("onPause() se ha ejecutado " + cPause + " vez/veces");
    }

    @Override
    protected void onStop() {
        super.onStop();
        cStop++;
        tvStop.setText("onStop() se ha ejecutado " + cStop + " vez/veces");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        cDestroy++;
        tvDestroy.setText("onDestroy() se ha ejecutado " + cDestroy + " vez/veces");
    }


    private void updateAll() {
        updateTvCreate();
        tvStart.setText("onStart() se ha ejecutado " + cStart + " vez/veces");
        tvRestart.setText("onRestart() se ha ejecutado " + cRestart + " vez/veces");
        tvPause.setText("onPause() se ha ejecutado " + cPause + " vez/veces");
        tvStop.setText("onStop() se ha ejecutado " + cStop + " vez/veces");
        tvDestroy.setText("onDestroy() se ha ejecutado " + cDestroy + " vez/veces");
    }


    private void updateTvCreate() {
        tvCreate.setText(
                "onCreate() se ha ejecutado " + cCreate + " vez/veces" +
                        "\nonResume() se ha ejecutado " + cResume + " vez/veces"
        );
    }
}