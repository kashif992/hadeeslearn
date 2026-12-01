package com.example.hadeeslearn;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ResetPasswordActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        String email = AccountStore.pendingRecoveryEmail(this);
        if (email == null) {
            AuthFlow.openLogin(this);
            return;
        }
        setContentView(R.layout.activity_reset_password);
        ((TextView) findViewById(R.id.tvResetEmail)).setText(getString(R.string.reset_email_label, email));

        TextInputLayout passwordLayout = findViewById(R.id.layoutResetPassword);
        TextInputLayout confirmLayout = findViewById(R.id.layoutResetConfirm);
        TextInputEditText password = findViewById(R.id.etResetPassword);
        TextInputEditText confirm = findViewById(R.id.etResetConfirm);
        findViewById(R.id.btnSaveNewPassword).setOnClickListener(v -> {
            passwordLayout.setError(null);
            confirmLayout.setError(null);
            String pass = value(password);
            String repeated = value(confirm);
            if (pass.length() < 8) {
                passwordLayout.setError(getString(R.string.error_password_short));
                return;
            }
            if (!pass.equals(repeated)) {
                confirmLayout.setError(getString(R.string.error_password_mismatch));
                return;
            }
            if (!AccountStore.finishRecovery(this, pass)) {
                Toast.makeText(this, R.string.error_recovery_expired, Toast.LENGTH_LONG).show();
                AuthFlow.openLogin(this);
                return;
            }
            Toast.makeText(this, R.string.password_reset_complete, Toast.LENGTH_SHORT).show();
            AuthFlow.openLogin(this);
        });
    }

    private static String value(TextInputEditText field) {
        return field.getText() == null ? "" : field.getText().toString().trim();
    }
}
