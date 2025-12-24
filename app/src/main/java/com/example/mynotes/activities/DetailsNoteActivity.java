package com.example.mynotes.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mynotes.R;
import com.example.mynotes.model.Note;

public class DetailsNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        TextView tvNom = findViewById(R.id.detail_nom);
        TextView tvDate = findViewById(R.id.detail_date);
        TextView tvPriorite = findViewById(R.id.detail_priorite);
        TextView tvDescription = findViewById(R.id.detail_description);
        Button btnBack = findViewById(R.id.btn_back);

        Note note = (Note) getIntent().getSerializableExtra("note");

        if (note != null) {
            tvNom.setText(note.getNom());
            tvDate.setText("Date: " + note.getDate());
            tvPriorite.setText("Priorité: " + note.getPriorite());
            tvDescription.setText(note.getDescription());
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
