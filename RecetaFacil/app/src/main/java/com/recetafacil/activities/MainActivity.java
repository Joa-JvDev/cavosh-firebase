package com.recetafacil.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import com.recetafacil.R;
import com.recetafacil.adapters.RecetaAdapter;
import com.recetafacil.models.Receta;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    private RecyclerView recyclerView;
    private RecetaAdapter adapter;
    private ProgressBar progressBar;
    private TextView tvVacio;
    private TextView tvBienvenida;

    private final List<Receta> recetaList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();
        db    = FirebaseFirestore.getInstance();

        FirebaseUser usuario = mAuth.getCurrentUser();
        if (usuario == null) {
            irALogin();
            return;
        }

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        progressBar  = findViewById(R.id.progress_bar);
        tvVacio      = findViewById(R.id.tv_vacio);
        tvBienvenida = findViewById(R.id.tv_bienvenida);
        recyclerView = findViewById(R.id.recycler_view);
        String nombre = usuario.getDisplayName() != null
                ? usuario.getDisplayName()
                : usuario.getEmail();
        tvBienvenida.setText("Hola, " + nombre + " 👋");

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new RecetaAdapter(this, recetaList);
        recyclerView.setAdapter(adapter);

        adapter.setOnRecetaClickListener(receta ->
            Toast.makeText(this,
                "🍽 " + receta.getNombre() + " — " + receta.getTiempo(),
                Toast.LENGTH_SHORT).show()
        );

        cargarRecetasDesdeFirestore();
    }

    private void cargarRecetasDesdeFirestore() {
        mostrarCarga(true);

        db.collection("recetas")
            .get()
            .addOnSuccessListener(querySnapshot -> {
                mostrarCarga(false);
                recetaList.clear();

                for (DocumentSnapshot doc : querySnapshot.getDocuments()) {
                    Receta receta = doc.toObject(Receta.class);
                    if (receta != null) {
                        receta.setId(doc.getId());
                        recetaList.add(receta);
                    }
                }

                adapter.notifyDataSetChanged();
                tvVacio.setVisibility(recetaList.isEmpty() ? View.VISIBLE : View.GONE);
            })
            .addOnFailureListener(e -> {
                mostrarCarga(false);
                Toast.makeText(this,
                    "Error al cargar recetas: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
            });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            cerrarSesion();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void cerrarSesion() {
        mAuth.signOut();
        irALogin();
    }

    private void irALogin() {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    private void mostrarCarga(boolean mostrar) {
        progressBar.setVisibility(mostrar ? View.VISIBLE : View.GONE);
        recyclerView.setVisibility(mostrar ? View.GONE : View.VISIBLE);
    }
}
