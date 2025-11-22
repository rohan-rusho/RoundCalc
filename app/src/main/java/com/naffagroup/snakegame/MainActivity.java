package com.naffagroup.snakegame;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MainActivity extends AppCompatActivity {

    private EditText inputNumber, inputDecimalPlaces;
    private AppCompatButton btnRound, btnCopyResult, btnShareResult, btnReset;
    private CardView resultCardRoundCalc;
    private TextView textRoundResult;
    private String roundedResult = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNumber = findViewById(R.id.inputNumber);
        inputDecimalPlaces = findViewById(R.id.inputDecimalPlaces);
        btnRound = findViewById(R.id.btnRound);
        btnCopyResult = findViewById(R.id.btnCopyResult);
        btnShareResult = findViewById(R.id.btnShareResult);
        btnReset = findViewById(R.id.btnReset);
        resultCardRoundCalc = findViewById(R.id.resultCardRoundCalc);
        textRoundResult = findViewById(R.id.textRoundResult);

        btnRound.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                roundNumber();
            }
        });

        btnCopyResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShareResult.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAll();
            }
        });
    }

    private void roundNumber() {
        String numberStr = inputNumber.getText().toString().trim();
        String decimalsStr = inputDecimalPlaces.getText().toString().trim();
        if (TextUtils.isEmpty(numberStr) || TextUtils.isEmpty(decimalsStr)) {
            Toast.makeText(this, "Please enter both number and decimals!", Toast.LENGTH_SHORT).show();
            return;
        }

        double value;
        int decimals;
        try {
            value = Double.parseDouble(numberStr);
            decimals = Integer.parseInt(decimalsStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (decimals < 0 || decimals > 10) {
            Toast.makeText(this, "Choose decimals from 0 to 10.", Toast.LENGTH_SHORT).show();
            return;
        }

        BigDecimal rounded = new BigDecimal(value).setScale(decimals, RoundingMode.HALF_UP);
        roundedResult = "Rounded: " + rounded.stripTrailingZeros().toPlainString();
        textRoundResult.setText(roundedResult);
        resultCardRoundCalc.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (TextUtils.isEmpty(roundedResult)) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("RoundCalc Result", roundedResult);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareResult() {
        if (TextUtils.isEmpty(roundedResult)) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, roundedResult + " (via RoundCalc!)");
        startActivity(Intent.createChooser(shareIntent, "Share RoundCalc Result"));
    }

    private void resetAll() {
        inputNumber.setText("");
        inputDecimalPlaces.setText("");
        roundedResult = "";
        textRoundResult.setText("Rounded result will appear here");
        resultCardRoundCalc.setVisibility(View.GONE);
    }
}