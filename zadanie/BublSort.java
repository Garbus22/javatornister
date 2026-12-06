package com.example.smalec;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText inputBox;
    private Button actionButton;
    private Button resetButton;
    private TextView outputLabel;
    private TextView warningLabel;

    private int[] numbersTab = new int[10];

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

        inputBox = findViewById(R.id.editLiczby);
        actionButton = findViewById(R.id.btnSortuj);
        resetButton = findViewById(R.id.btnWyczysc);
        outputLabel = findViewById(R.id.txtWynik);
        warningLabel = findViewById(R.id.txtBlad);

        actionButton.setOnClickListener(v -> {
            outputLabel.setText("");
            warningLabel.setText("");

            String content = inputBox.getText().toString().trim();

            if (content.isEmpty()) {
                warningLabel.setText("Pole jest puste. Wpisz 10 liczb.");
            } else {
                content = content.replace(",", " ");
                String[] tokens = content.split("\\s+");

                if (tokens.length != 10) {
                    warningLabel.setText("Podaj dokładnie 10 liczb. Podano: " + tokens.length);
                } else {
                    try {
                        for (int i = 0; i < numbersTab.length; i++) {
                            numbersTab[i] = Integer.parseInt(tokens[i]);
                        }
                        sortData(numbersTab);
                    } catch (NumberFormatException e) {
                        warningLabel.setText("Błąd: wszystkie wartości muszą być liczbami całkowitymi.");
                    }
                }
            }
        });

        resetButton.setOnClickListener(v -> {
            inputBox.setText("");
            outputLabel.setText("");
            warningLabel.setText("");
        });
    }

    public void showResult(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length - 1; i++) {
            sb.append(arr[i]).append(", ");
        }
        sb.append(arr[arr.length - 1]);
        outputLabel.setText(sb.toString());
    }

    public void sortData(int[] arr) {
        int length = arr.length;
        for (int i = 0; i < length - 1; i++) {
            for (int j = 0; j < length - 1; j++) {
                int tempValue = arr[j];

                if (tempValue < arr[j + 1]) {
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tempValue;
                }
            }
        }
        showResult(arr);
    }
}
