package com.example.lab2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lab2.utils.chars_counter;
import com.example.lab2.utils.numbers_counter;
import com.example.lab2.utils.sentences_counter;
import com.example.lab2.utils.words_counter;

public class MainActivity extends AppCompatActivity {

    private TextView resultLabel;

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

        this.resultLabel = (TextView) findViewById(R.id.resultLabel);
        Button btnCount = (Button) findViewById(R.id.btnCount);
        Spinner spinner=(Spinner) findViewById(R.id.spinnerElement);
        EditText inputTextElement = (EditText) findViewById(R.id.inputTextElement);
        resultLabel.setVisibility(View.INVISIBLE);

        btnCount.setOnClickListener(v -> {
            String textToAnalyze = inputTextElement.getText().toString();
            if (textToAnalyze.trim().isEmpty()) {
                Toast.makeText(MainActivity.this, "Будь ласка, введіть текст для аналізу", Toast.LENGTH_SHORT).show();
                resultLabel.setVisibility(View.INVISIBLE);
                return;
            }
            String userСhoice = spinner.getSelectedItem().toString();
            resultLabel.setVisibility(View.VISIBLE);
            String resText = getString(R.string.textResultForResultLabel);
            switch (userСhoice) {
                case "Sentences":
                    sentences_counter sc = new sentences_counter();
                    int scResult = sc.countSentencesDynamic(textToAnalyze);
                    resultLabel.setText(resText + String.valueOf(scResult));
                    break;
                case "Words":
                    words_counter wc = new words_counter();
                    int wcResult = wc.countWordsDynamic(textToAnalyze);
                    resultLabel.setText(resText + String.valueOf(wcResult));
                    break;
                case "Chars":
                    chars_counter cc = new chars_counter();
                    int ccDynamicResult = cc.countCharsDynamic(textToAnalyze);
                    resultLabel.setText(resText + String.valueOf(ccDynamicResult));
                    break;
                case "Numbers":
                    numbers_counter nc = new numbers_counter();
                    int ncResult = nc.countNumbersDynamic(textToAnalyze);
                    resultLabel.setText(resText + String.valueOf(ncResult));
                    break;
            }
        });

    }
}
