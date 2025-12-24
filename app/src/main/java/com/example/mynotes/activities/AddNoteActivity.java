package com.example.mynotes.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mynotes.R;
import com.example.mynotes.data.NoteRepository;
import com.example.mynotes.model.Note;

public class AddNoteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        final EditText etNom = findViewById(R.id.et_nom);
        final EditText etDescription = findViewById(R.id.et_description);
        final EditText etDate = findViewById(R.id.et_date);
        final Spinner spinnerPriorite = findViewById(R.id.spinner_priorite);
        Button btnSave = findViewById(R.id.btn_save);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nom = etNom.getText().toString();
                String description = etDescription.getText().toString();
                String date = etDate.getText().toString();
                String priorite = spinnerPriorite.getSelectedItem().toString();

                if (!nom.isEmpty()) {
                    Note newNote = new Note(nom, description, date, priorite);
                    NoteRepository.getInstance().addNote(newNote);
                    Toast.makeText(AddNoteActivity.this, "Note ajoutée", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(AddNoteActivity.this, "Le nom est obligatoire", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
