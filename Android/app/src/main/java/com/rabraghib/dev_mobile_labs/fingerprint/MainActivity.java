package com.rabraghib.dev_mobile_labs.fingerprint;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.rabraghib.dev_mobile_labs.R;

import java.util.concurrent.Executor;

public class MainActivity extends AppCompatActivity {

    private TextView tvProfileDetails;
    private Button btnLoginFingerprint;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.fingerprint_activity);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.tv_profile_details), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvProfileDetails = findViewById(R.id.tv_profile_details);
        btnLoginFingerprint = findViewById(R.id.btn_login_fingerprint);

        btnLoginFingerprint.setOnClickListener(v -> authenticateFingerprint());
    }

    private void authenticateFingerprint() {
        Executor executor = ContextCompat.getMainExecutor(this);
        BiometricPrompt biometricPrompt = new BiometricPrompt(MainActivity.this, executor,
                new BiometricPrompt.AuthenticationCallback() {
                    @Override
                    public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                        super.onAuthenticationError(errorCode, errString);
                        Toast.makeText(getApplicationContext(), "Authentication error: " + errString,
                                Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                        super.onAuthenticationSucceeded(result);
                        showProfileDetails();
                    }

                    @Override
                    public void onAuthenticationFailed() {
                        super.onAuthenticationFailed();
                        Toast.makeText(getApplicationContext(), "Authentication failed. Try again.", Toast.LENGTH_SHORT)
                                .show();
                    }
                });

        BiometricPrompt.PromptInfo promptInfo = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Biometric login")
                .setSubtitle("Log in using your biometric credential or Device PIN")
                .setAllowedAuthenticators(androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_STRONG
                        | androidx.biometric.BiometricManager.Authenticators.DEVICE_CREDENTIAL)
                .build();

        biometricPrompt.authenticate(promptInfo);
    }

    private void showProfileDetails() {
        btnLoginFingerprint.setVisibility(View.GONE);
        tvProfileDetails.setVisibility(View.VISIBLE);
        tvProfileDetails
                .setText("Welcome back, Rabraghib!\n\nEmail: admin@devmobilelabs.com\nRole: Super Administrator");
    }
}