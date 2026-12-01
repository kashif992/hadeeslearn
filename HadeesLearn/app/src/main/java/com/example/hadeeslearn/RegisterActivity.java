package com.example.hadeeslearn;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_register);

        TextInputLayout nameLayout = findViewById(R.id.layoutRegisterName);
        TextInputLayout emailLayout = findViewById(R.id.layoutRegisterEmail);
        TextInputLayout passwordLayout = findViewById(R.id.layoutRegisterPassword);
        TextInputLayout confirmLayout = findViewById(R.id.layoutRegisterConfirm);
        TextInputEditText name = findViewById(R.id.etRegisterName);
        TextInputEditText email = findViewById(R.id.etRegisterEmail);
        TextInputEditText password = findViewById(R.id.etRegisterPassword);
        TextInputEditText confirm = findViewById(R.id.etRegisterConfirm);

        findViewById(R.id.btnRegister).setOnClickListener(v -> {
            nameLayout.setError(null);
            emailLayout.setError(null);
            passwordLayout.setError(null);
            confirmLayout.setError(null);
            String fullName = value(name);
            String mail = value(email);
            String pass = value(password);
            String repeated = value(confirm);

            if (fullName.length() < 2) {
                nameLayout.setError(getString(R.string.error_name_required));
                return;
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(mail).matches()) {
                emailLayout.setError(getString(R.string.error_email_invalid));
                return;
            }
            if (pass.length() < 8) {
                passwordLayout.setError(getString(R.string.error_password_short));
                return;
            }
            if (!pass.equals(repeated)) {
                confirmLayout.setError(getString(R.string.error_password_mismatch));
                return;
            }
            if (!AccountStore.register(this, fullName, mail, pass)) {
                emailLayout.setError(getString(R.string.error_email_exists));
                return;
            }
            Toast.makeText(this, R.string.registration_complete, Toast.LENGTH_SHORT).show();
            AuthFlow.openDashboard(this);
        });
        findViewById(R.id.btnRegisterBack).setOnClickListener(v -> finish());
    }

    private static String value(TextInputEditText field) {
        return field.getText() == null ? "" : field.getText().toString().trim();
    }
}
