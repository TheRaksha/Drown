package com.example.letsgetdeep; // Ersetze dies mit deinem Paketnamen

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton; // Wichtig: Wieder importieren
import android.widget.TextView;

public class LevelActivity extends AppCompatActivity {

    private int currentLevel;
    private TextView levelTitleTextView;
    private TextView questionTextView;
    private QuestionManager questionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(getResources().getColor(android.R.color.black, getTheme()));

        setContentView(R.layout.activity_level);

        questionManager = new QuestionManager(this);
        currentLevel = getIntent().getIntExtra("LEVEL_NUMBER", 1);

        levelTitleTextView = findViewById(R.id.levelTitleTextView);
        questionTextView = findViewById(R.id.questionTextView);
        Button menuButton = findViewById(R.id.menuButton);
        Button anotherQuestionButton = findViewById(R.id.anotherQuestionButton);
        Button nextLevelButton = findViewById(R.id.nextLevelButton);
        ImageButton shareButton = findViewById(R.id.shareButton);
        switch (currentLevel) {
            case 4:
                levelTitleTextView.setText(getString(R.string.level_4_infinite));
                nextLevelButton.setVisibility(View.GONE);
                break;
            case 5:
                levelTitleTextView.setText(getString(R.string.random_mode_title));
                nextLevelButton.setVisibility(View.GONE);
                break;
            default:
                String levelPrefix = getString(R.string.level_title_prefix);
                levelTitleTextView.setText(levelPrefix + " " + currentLevel);
                break;
        }

        loadNewQuestion();

        menuButton.setOnClickListener(v -> finish());
        anotherQuestionButton.setOnClickListener(v -> loadNewQuestion());

        nextLevelButton.setOnClickListener(v -> {
            if (currentLevel < 4) {
                int nextLevelNumber = currentLevel + 1;
                Intent intent = new Intent(LevelActivity.this, LevelActivity.class);
                intent.putExtra("LEVEL_NUMBER", nextLevelNumber);
                startActivity(intent);
                finish();
            }
        });

        shareButton.setOnClickListener(v -> {
            String currentQuestion = questionTextView.getText().toString();
            if (!currentQuestion.isEmpty()) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                String shareSuffix = getString(R.string.share_text_suffix);
                String shareText = currentQuestion + shareSuffix;
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
                startActivity(Intent.createChooser(shareIntent, "Share question via..."));
            }
        });
    }

    private void loadNewQuestion() {
        String question = questionManager.getRandomQuestion(currentLevel);
        questionTextView.setText(question);
    }
}
