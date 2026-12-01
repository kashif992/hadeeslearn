package com.example.hadeeslearn;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (!AccountStore.hasSession(this)) {
            AuthFlow.openLogin(this);
            return;
        }
        setContentView(R.layout.activity_dashboard);
        TextView greeting = findViewById(R.id.tvDashboardGreeting);
        greeting.setText(getString(R.string.dashboard_greeting, AccountStore.currentName(this)));
        findViewById(R.id.btnOpenProfile).setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        findViewById(R.id.cardModuleHadith).setOnClickListener(v -> openHadithLibrary());
        findViewById(R.id.cardModuleTranslation).setOnClickListener(v -> openHadithLibrary());
        findViewById(R.id.cardModuleExplanation).setOnClickListener(v -> openHadithLibrary());
    }

    private void openHadithLibrary() {
        startActivity(new Intent(this, HomeActivity.class));
    }
}
