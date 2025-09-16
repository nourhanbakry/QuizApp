package com.example.quizapp.ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quizapp.R;
import com.example.quizapp.databinding.ActivityMainBinding;
import com.example.quizapp.logic.DataManager;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    ActivityMainBinding binding;
    DataManager dataManager = new DataManager();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        binding.yesBtn.setOnClickListener(this);
        binding.noBtn.setOnClickListener(this);
        binding.nextBtn.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.yes_btn){
            dataManager.checkAnswer(true,binding.yesBtn,binding.noBtn,binding.nextBtn);
        }else if (id == R.id.no_btn){
            dataManager.checkAnswer(false,binding.noBtn,binding.yesBtn,binding.nextBtn);
        } else if (id == R.id.next_btn){
            if (!dataManager.isLastQ()){
                dataManager.next(binding.quesText,binding.quesImage,binding.yesBtn,binding.noBtn,binding.nextBtn,MainActivity.this);
            } else {
                Intent intent = new Intent(MainActivity.this, ScoreActivity.class);
                intent.putExtra("UserScore",dataManager.getUserScore());
                intent.putExtra("FullMark",dataManager.getFullMark());
                startActivity(intent);
            }
        }
    }
}