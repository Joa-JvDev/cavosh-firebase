package com.recetafacil.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.login.LoginResult;
import com.facebook.login.widget.LoginButton;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FacebookAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;

import com.recetafacil.R;

public class LoginActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private GoogleSignInClient googleClient;
    private ActivityResultLauncher<Intent> googleLauncher;
    private CallbackManager callbackManager;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        mAuth = FirebaseAuth.getInstance();

        if (mAuth.getCurrentUser() != null) {
            irAMain();
            return;
        }

        setContentView(R.layout.activity_login);
        progressBar = findViewById(R.id.progress_bar);

        configurarGoogle();
        configurarFacebook();
    }

    private void configurarGoogle() {
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(
                GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail()
                .build();

        googleClient = GoogleSignIn.getClient(this, gso);

        googleLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    mostrarCarga(false);
                    if (result.getResultCode() == RESULT_OK) {
                        Task<GoogleSignInAccount> task =
                                GoogleSignIn.getSignedInAccountFromIntent(result.getData());
                        manejarResultadoGoogle(task);
                    } else {
                        mostrarError("Login cancelado. Código: " + result.getResultCode());
                    }
                }
        );

        SignInButton btnGoogle = findViewById(R.id.btn_google);
        btnGoogle.setSize(SignInButton.SIZE_WIDE);
        btnGoogle.setOnClickListener(v -> {
            mostrarCarga(true);
            googleLauncher.launch(googleClient.getSignInIntent());
        });
    }

    private void manejarResultadoGoogle(Task<GoogleSignInAccount> task) {
        try {
            GoogleSignInAccount account = task.getResult(ApiException.class);

            AuthCredential credential =
                    GoogleAuthProvider.getCredential(account.getIdToken(), null);

            mAuth.signInWithCredential(credential)
                    .addOnSuccessListener(this, authResult -> {
                        irAMain();
                    })
                    .addOnFailureListener(this, e -> {
                        mostrarCarga(false);
                        mostrarError("Google: " + e.getMessage());
                    });

        } catch (ApiException e) {
            mostrarCarga(false);
            mostrarError("Error código: " + e.getStatusCode());
        }
    }

    private void configurarFacebook() {
        callbackManager = CallbackManager.Factory.create();

        LoginButton btnFacebook = findViewById(R.id.btn_facebook);
        btnFacebook.setPermissions("email", "public_profile");

        btnFacebook.registerCallback(callbackManager,
                new FacebookCallback<LoginResult>() {

                    @Override
                    public void onSuccess(LoginResult loginResult) {
                        mostrarCarga(true);
                        AuthCredential credential = FacebookAuthProvider
                                .getCredential(loginResult.getAccessToken().getToken());

                        mAuth.signInWithCredential(credential)
                                .addOnSuccessListener(LoginActivity.this, r -> irAMain())
                                .addOnFailureListener(LoginActivity.this, e -> {
                                    mostrarCarga(false);
                                    mostrarError("Facebook: " + e.getMessage());
                                });
                    }

                    @Override
                    public void onCancel() {
                        mostrarError("Login cancelado");
                    }

                    @Override
                    public void onError(FacebookException e) {
                        mostrarError("Error Facebook: " + e.getMessage());
                    }
                });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        callbackManager.onActivityResult(requestCode, resultCode, data);
    }

    private void irAMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    private void mostrarCarga(boolean mostrar) {
        progressBar.setVisibility(mostrar ? View.VISIBLE : View.GONE);
    }

    private void mostrarError(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
    }
}
