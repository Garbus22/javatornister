package com.example.maciek;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private final int KOLOR_BAZA = Color.parseColor("#121212");
    private final int PANEL_TLO = Color.parseColor("#3F51B5");
    private final int PANEL_TEKST = Color.parseColor("#FFFFFF");
    private SeekBar suwakTekst;
    private TextView infoTekst;
    private TextView txtTekst;
    private View boxKwadrat;
    private TextView infoKwadrat;
    private Button btnMniej;
    private Button btnWiecej;
    private int wartoscKwadrat = 100;
    private LinearLayout kontenerPanel;
    private TextView txtPanel;
    private SeekBar suwakPanel;
    private TextView infoPanel;
    private RadioGroup grupaRadio;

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

        suwakTekst = findViewById(R.id.suwakTekst);
        txtTekst = findViewById(R.id.txtTekst);
        infoTekst = findViewById(R.id.infoTekst);
        obsluzTekst(100);

        suwakTekst.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                obsluzTekst(progress);
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        boxKwadrat = findViewById(R.id.boxKwadrat);
        infoKwadrat = findViewById(R.id.infoKwadrat);
        btnMniej = findViewById(R.id.btnMniej);
        btnWiecej = findViewById(R.id.btnWiecej);
        obsluzKwadrat();

        btnMniej.setOnClickListener(v -> {
            wartoscKwadrat -= 10;
            obsluzKwadrat();
        });

        btnWiecej.setOnClickListener(v -> {
            wartoscKwadrat += 10;
            obsluzKwadrat();
        });

        kontenerPanel = findViewById(R.id.kontenerPanel);
        txtPanel = findViewById(R.id.txtPanel);
        suwakPanel = findViewById(R.id.suwakPanel);
        infoPanel = findViewById(R.id.infoPanel);
        grupaRadio = findViewById(R.id.grupaRadio);
        obsluzPanel(100);

        suwakPanel.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                obsluzPanel(progress);
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        grupaRadio.setOnCheckedChangeListener((group, checkedId) -> obsluzPanel(suwakPanel.getProgress()));
    }

    private void obsluzTekst(int poziom) {
        int alfa = 255 * poziom / 100;
        infoTekst.setText("Przezroczystość tekstu: " + poziom + "%");
        txtTekst.setTextColor(ColorUtils.setAlphaComponent(KOLOR_BAZA, alfa));
    }

    private void obsluzKwadrat() {
        boxKwadrat.setAlpha(wartoscKwadrat / 100f);
        infoKwadrat.setText("Przezroczystość kwadratu: " + wartoscKwadrat + "%");
        btnMniej.setEnabled(wartoscKwadrat > 0);
        btnWiecej.setEnabled(wartoscKwadrat < 100);
    }

    private void obsluzPanel(int poziom) {
        int alfa = 255 * poziom / 100;

        kontenerPanel.setAlpha(1f);
        kontenerPanel.setBackgroundColor(PANEL_TLO);
        txtPanel.setTextColor(PANEL_TEKST);

        int zaznaczone = grupaRadio.getCheckedRadioButtonId();
        if (zaznaczone == R.id.radioTlo) {
            kontenerPanel.setBackgroundColor(ColorUtils.setAlphaComponent(PANEL_TLO, alfa));
        } else if (zaznaczone == R.id.radioNapis) {
            txtPanel.setTextColor(ColorUtils.setAlphaComponent(PANEL_TEKST, alfa));
        } else {
            kontenerPanel.setAlpha(poziom / 100f);
        }

        infoPanel.setText("Przezroczystość: " + poziom + "%");
    }
}
