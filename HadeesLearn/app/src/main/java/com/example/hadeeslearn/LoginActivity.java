package com.example.hadeeslearn;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (AccountStore.hasSession(this)) {
            AuthFlow.openDashboard(this);
            return;
        }
        setContentView(R.layout.activity_login);

        TextInputLayout identifierLayout = findViewById(R.id.layoutLoginIdentifier);
        TextInputLayout passwordLayout = findViewById(R.id.layoutLoginPassword);
        TextInputEditText identifier = findViewById(R.id.etLoginIdentifier);
        TextInputEditText password = findViewById(R.id.etLoginPassword);

        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            identifierLayout.setError(null);
            passwordLayout.setError(null);
            String user = value(identifier);
            String pass = value(password);
            if (user.isEmpty()) {
                identifierLayout.setError(getString(R.string.error_identifier_required));
                return;
            }
            if (pass.isEmpty()) {
                passwordLayout.setError(getString(R.string.error_password_required));
                return;
            }
            if (AccountStore.login(this, user, pass)) {
                AuthFlow.openDashboard(this);
            } else {
                passwordLayout.setError(getString(R.string.error_login_invalid));
            }
        });
        findViewById(R.id.btnOpenRegister).setOnClickListener(v -> startActivity(new android.content.Intent(this, RegisterActivity.class)));
        findViewById(R.id.btnOpenForgot).setOnClickListener(v -> startActivity(new android.content.Intent(this, ForgotPasswordActivity.class)));
    }

    private static String value(TextInputEditText field) {
        return field.getText() == null ? "" : field.getText().toString().trim();
    }
}
