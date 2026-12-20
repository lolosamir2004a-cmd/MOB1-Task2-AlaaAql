package com.example.tipcalculatorapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tipcalculatorapp.databinding.ActivityMainBinding;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // عرض قيمة ابتدائية (0.00) عند تشغيل التطبيق
        calculateTip();

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // لا حاجة لإجراء قبل التغيير
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
                // تم الحساب في onTextChanged
            }
        };

        binding.etBillAmount.addTextChangedListener(watcher);
        binding.etTipPercentage.addTextChangedListener(watcher);

        binding.switchRoundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());
    }

    private void calculateTip() {
        String billText = binding.etBillAmount.getText() != null
                ? binding.etBillAmount.getText().toString().trim()
                : "";
        String tipPercentText = binding.etTipPercentage.getText() != null
                ? binding.etTipPercentage.getText().toString().trim()
                : "";

        double billAmount = parseDoubleSafe(billText);
        double tipPercentage = parseDoubleSafe(tipPercentText);

        double tip = billAmount * (tipPercentage / 100.0);

        if (binding.switchRoundUp.isChecked()) {
            tip = Math.ceil(tip);
        }

        // تنسيق المبلغ بالدولار الأمريكي
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);
        String formattedTip = currencyFormat.format(tip);

        binding.tvTipResult.setText(getString(R.string.tip_amount, formattedTip));
    }

    private double parseDoubleSafe(String value) {
        if (value.isEmpty() || value.equals(".")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}