package com.app.discountfinal;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextPrice, editTextDiscount;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textDiscountFinalResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPrice = findViewById(R.id.editTextPrice);
        editTextDiscount = findViewById(R.id.editTextDiscount);
        btnCalculate = findViewById(R.id.btnCalculateFinal);
        btnCopy = findViewById(R.id.btnCopyFinal);
        btnShare = findViewById(R.id.btnShareFinal);
        btnReset = findViewById(R.id.btnResetFinal);
        resultCard = findViewById(R.id.resultCardDiscountFinal);
        textDiscountFinalResult = findViewById(R.id.textDiscountFinalResult);

        resultCard.setVisibility(View.VISIBLE);
        textDiscountFinalResult.setText("Final price will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateFinal();
            }
        });

        btnCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyResult();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareResult();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });
    }

    private void calculateFinal() {
        String priceStr = editTextPrice.getText().toString().trim();
        String discountStr = editTextDiscount.getText().toString().trim();

        if (priceStr.isEmpty() || discountStr.isEmpty()) {
            Toast.makeText(this, "Enter price and discount.", Toast.LENGTH_SHORT).show();
            return;
        }

        double price, discountPercent;
        try {
            price = Double.parseDouble(priceStr.replaceAll("[^0-9.]", ""));
            discountPercent = Double.parseDouble(discountStr.replaceAll("[^0-9.]", ""));
        } catch (Exception e) {
            Toast.makeText(this, "Enter valid numbers.", Toast.LENGTH_SHORT).show();
            return;
        }

        double afterDiscount = price * (1 - discountPercent / 100);
        double afterTax = afterDiscount * 1.05;
        resultText = String.format("Final price: %.2f", afterTax);

        textDiscountFinalResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("DiscountFinal Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextPrice.setText("");
        editTextDiscount.setText("");
        resultText = "";
        textDiscountFinalResult.setText("Final price will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}