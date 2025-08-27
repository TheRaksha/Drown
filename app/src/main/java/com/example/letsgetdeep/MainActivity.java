package com.example.letsgetdeep; // Ersetze dies mit deinem Paketnamen

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    private ImageButton languageSwitchButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Der Code für die Statusleiste wurde entfernt, da dies jetzt vom Theme gehandhabt wird.

        loadLocale();
        setContentView(R.layout.activity_main);

        Button level1Button = findViewById(R.id.level1Button);
        Button level2Button = findViewById(R.id.level2Button);
        Button level3Button = findViewById(R.id.level3Button);
        Button level4Button = findViewById(R.id.level4Button);
        Button randomModeButton = findViewById(R.id.randomModeButton);
        languageSwitchButton = findViewById(R.id.languageSwitchButton);

        level1Button.setOnClickListener(v -> startLevel(1));
        level2Button.setOnClickListener(v -> startLevel(2));
        level3Button.setOnClickListener(v -> startLevel(3));
        level4Button.setOnClickListener(v -> startLevel(4));
        randomModeButton.setOnClickListener(v -> startLevel(5));

        languageSwitchButton.setOnClickListener(v -> {
            String currentLang = getResources().getConfiguration().locale.getLanguage();
            if (currentLang.equals("de")) {
                setLocale("en");
            } else {
                setLocale("de");
            }
            recreate();
        });

        updateFlagIcon();
    }

    private void startLevel(int levelNumber) {
        Intent intent = new Intent(MainActivity.this, LevelActivity.class);
        intent.putExtra("LEVEL_NUMBER", levelNumber);
        startActivity(intent);
    }

    private void setLocale(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources res = getResources();
        Configuration config = new Configuration(res.getConfiguration());
        config.setLocale(locale);
        res.updateConfiguration(config, res.getDisplayMetrics());

        SharedPreferences.Editor editor = getSharedPreferences("Settings", MODE_PRIVATE).edit();
        editor.putString("My_Lang", langCode);
        editor.apply();
    }

    public void loadLocale() {
        SharedPreferences prefs = getSharedPreferences("Settings", MODE_PRIVATE);
        String language = prefs.getString("My_Lang", "en");
        setLocale(language);
    }

    private void updateFlagIcon() {
        String currentLang = getResources().getConfiguration().locale.getLanguage();
        if (currentLang.equals("de")) {
            languageSwitchButton.setImageResource(R.drawable.flag_de);
        } else {
            languageSwitchButton.setImageResource(R.drawable.flag_gb);
        }
    }
}
