package com.example.hadeeslearn;

import android.os.Bundle;
import android.util.Patterns;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ForgotPasswordActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_forgot_password);

        TextInputLayout emailLayout = findViewById(R.id.layoutRecoveryEmail);
        TextInputEditText email = findViewById(R.id.etRecoveryEmail);
        findViewById(R.id.btnStartRecovery).setOnClickListener(v -> {
            emailLayout.setError(null);
            String mail = email.getText() == null ? "" : email.getText().toString().trim();
            if (!Patterns.EMAIL_ADDRESS.matcher(mail).matches()) {
                emailLayout.setError(getString(R.string.error_email_invalid));
                return;
            }
            if (!AccountStore.startRecovery(this, mail)) {
                emailLayout.setError(getString(R.string.error_recovery_account_missing));
                return;
            }
            startActivity(new android.content.Intent(this, ResetPasswordActivity.class));
        });
        findViewById(R.id.btnRecoveryBack).setOnClickListener(v -> finish());
    }
}
