package com.example.lemonadeapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lemonadeapp.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private static final int STAGE_SELECT = 1;
    private static final int STAGE_SQUEEZE = 2;
    private static final int STAGE_DRINK = 3;
    private static final int STAGE_RESTART = 4;

    private ActivityMainBinding binding;
    private final Random random = new Random();

    private int currentStage = STAGE_SELECT;
    private int squeezeCount = 0;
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
        updateUi();

        binding.ivLemonStage.setOnClickListener(v -> handleStageClick());
    }

    private void handleStageClick() {
        switch (currentStage) {
            case STAGE_SELECT:
                currentStage = STAGE_SQUEEZE;
                // عدد عشوائي من الضغطات بين 2 و 4
                squeezeCount = random.nextInt(3) + 2;
                break;

            case STAGE_SQUEEZE:
                squeezeCount--;
                if (squeezeCount <= 0) {
                    currentStage = STAGE_DRINK;
                }
                break;

            case STAGE_DRINK:
                currentStage = STAGE_RESTART;
                break;

            case STAGE_RESTART:
            default:
                currentStage = STAGE_SELECT;
                break;
        }

        updateUi();
    }

    private void updateUi() {
        switch (currentStage) {
            case STAGE_SELECT:
                binding.ivLemonStage.setImageResource(R.drawable.lemon_tree);
                binding.tvInstruction.setText(R.string.tap_tree);
                break;

            case STAGE_SQUEEZE:
                binding.ivLemonStage.setImageResource(R.drawable.lemon_squeeze);
                binding.tvInstruction.setText(R.string.keep_tapping);
                break;

            case STAGE_DRINK:
                binding.ivLemonStage.setImageResource(R.drawable.lemon_drink);
                binding.tvInstruction.setText(R.string.tap_drink);
                break;

            case STAGE_RESTART:
            default:
                binding.ivLemonStage.setImageResource(R.drawable.lemon_restart);
                binding.tvInstruction.setText(R.string.tap_restart);
                break;
        }
    }
}