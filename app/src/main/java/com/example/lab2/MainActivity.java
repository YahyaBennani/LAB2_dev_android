package com.example.lab2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText     editSurface;
    private EditText     editPieces;
    private CheckBox     checkPiscine;
    private Button       btnCalculer;
    private Button       btnReset;
    private TextView     tvResultat;
    private TextView     tvDetailSurface;
    private TextView     tvDetailPieces;
    private TextView     tvDetailPiscine;
    private LinearLayout layoutResultat;

    // Taux de calcul
    private static final double TAUX_SURFACE = 12.50;  // € par m²
    private static final double TAUX_PIECE   = 85.00;  // € par pièce
    private static final double TAXE_PISCINE = 200.00; // € forfait

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editSurface     = findViewById(R.id.edit_surface);
        editPieces      = findViewById(R.id.edit_pieces);
        checkPiscine    = findViewById(R.id.check_piscine);
        btnCalculer     = findViewById(R.id.btn_calculer);
        btnReset        = findViewById(R.id.btn_reset);
        tvResultat      = findViewById(R.id.tv_resultat);
        tvDetailSurface = findViewById(R.id.tv_detail_surface);
        tvDetailPieces  = findViewById(R.id.tv_detail_pieces);
        tvDetailPiscine = findViewById(R.id.tv_detail_piscine);
        layoutResultat  = findViewById(R.id.layout_resultat);

        layoutResultat.setVisibility(View.GONE);

        btnCalculer.setOnClickListener(v -> calculer());
        btnReset.setOnClickListener(v -> reinitialiser());
    }

    private void calculer() {
        String strSurface = editSurface.getText().toString().trim();
        String strPieces  = editPieces.getText().toString().trim();

        if (strSurface.isEmpty()) {
            editSurface.setError("Champ obligatoire");
            editSurface.requestFocus();
            return;
        }
        if (strPieces.isEmpty()) {
            editPieces.setError("Champ obligatoire");
            editPieces.requestFocus();
            return;
        }

        double surface = Double.parseDouble(strSurface);
        int    pieces  = Integer.parseInt(strPieces);

        if (surface <= 0) {
            editSurface.setError("Valeur invalide");
            return;
        }
        if (pieces <= 0) {
            editPieces.setError("Valeur invalide");
            return;
        }

        double partSurface = surface * TAUX_SURFACE;
        double partPieces  = pieces  * TAUX_PIECE;
        double partPiscine = checkPiscine.isChecked() ? TAXE_PISCINE : 0;
        double total       = partSurface + partPieces + partPiscine;

        tvDetailSurface.setText(surface + " m²  x  " + TAUX_SURFACE + " €  =  "
                + String.format("%.2f", partSurface) + " €");

        tvDetailPieces.setText(pieces + " pièces  x  " + TAUX_PIECE + " €  =  "
                + String.format("%.2f", partPieces) + " €");

        if (checkPiscine.isChecked()) {
            tvDetailPiscine.setVisibility(View.VISIBLE);
            tvDetailPiscine.setText("Piscine (forfait)  =  "
                    + String.format("%.2f", TAXE_PISCINE) + " €");
        } else {
            tvDetailPiscine.setVisibility(View.GONE);
        }

        tvResultat.setText("TOTAL : " + String.format("%.2f", total) + " €");
        layoutResultat.setVisibility(View.VISIBLE);

        Toast.makeText(this, "Calcul effectué !", Toast.LENGTH_SHORT).show();
    }

    private void reinitialiser() {
        editSurface.setText("");
        editPieces.setText("");
        checkPiscine.setChecked(false);
        layoutResultat.setVisibility(View.GONE);
        editSurface.requestFocus();
    }
}