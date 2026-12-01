package com.example.hadeeslearn;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (!AccountStore.hasSession(this)) {
            AuthFlow.openLogin(this);
            return;
        }
        setContentView(R.layout.activity_profile);
        String name = AccountStore.currentName(this);
        String email = AccountStore.currentEmail(this);
        ((TextView) findViewById(R.id.tvProfileName)).setText(name);
        ((TextView) findViewById(R.id.tvProfileEmail)).setText(email);
        ((TextView) findViewById(R.id.tvProfileInitial)).setText(name.isEmpty() ? "H" : name.substring(0, 1).toUpperCase());
        findViewById(R.id.btnProfileBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            AccountStore.logout(this);
            AuthFlow.openLogin(this);
        });
    }
}
