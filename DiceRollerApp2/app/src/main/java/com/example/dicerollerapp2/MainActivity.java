package com.example.dicerollerapp2;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.dicerollerapp2.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
public static ActivityMainBinding mainBinding;
private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

                // عرض وجه عشوائي أو وجه أولي عند الفتح
                rollDice();

                mainBinding.btnRoll.setOnClickListener(v -> rollDice());
            }

            private void rollDice() {
                int diceNumber = random.nextInt(6) + 1; // يولّد رقماً من 1 إلى 6

                int drawableRes;
                switch (diceNumber) {
                    case 1:
                        drawableRes = R.drawable.dice_1;
                        break;
                    case 2:
                        drawableRes = R.drawable.dice_2;
                        break;
                    case 3:
                        drawableRes = R.drawable.dice_3;
                        break;
                    case 4:
                        drawableRes = R.drawable.dice_4;
                        break;
                    case 5:
                        drawableRes = R.drawable.dice_5;
                        break;
                    case 6:
                    default:
                        drawableRes = R.drawable.dice_6;
                        break;
                }

                mainBinding.ivDice.setImageResource(drawableRes);
                mainBinding.ivDice.setContentDescription("Dice showing " + diceNumber);
            }

}