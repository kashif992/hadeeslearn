package com.example.hadeeslearn;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (AccountStore.hasSession(this)) {
            AuthFlow.openDashboard(this);
            return;
        }
        setContentView(R.layout.activity_welcome);
        findViewById(R.id.btnWelcomeLogin).setOnClickListener(v -> AuthFlow.openLogin(this));
    }
}
