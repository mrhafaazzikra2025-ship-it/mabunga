package com.example.noteapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.noteapp.database.Note;
import com.example.noteapp.viewmodel.NoteViewModel;

public class AddEditNoteActivity extends AppCompatActivity {

    private EditText etTitle, etContent;
    private Button btnSave;
    private NoteViewModel noteViewModel;

    private int noteId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_add_edit_note);

        etTitle = findViewById(R.id.et_title);
        etContent = findViewById(R.id.et_content);
        btnSave = findViewById(R.id.btn_save);

        noteViewModel =
                new ViewModelProvider(this).get(NoteViewModel.class);

        Intent intent = getIntent();

        if (intent.hasExtra("note_id")) {

            noteId = intent.getIntExtra("note_id", -1);

            String title = intent.getStringExtra("note_title");
            String content = intent.getStringExtra("note_content");

            etTitle.setText(title);
            etContent.setText(content);

            setTitle("Edit Note");

        } else {
            setTitle("Add Note");
        }

        btnSave.setOnClickListener(v -> saveNote());
    }

    private void saveNote() {

        String title =
                etTitle.getText().toString().trim();

        String content =
                etContent.getText().toString().trim();

        if (title.isEmpty()) {

            etTitle.setError("Title is required");
            etTitle.requestFocus();

            return;
        }

        if (noteId == -1) {

            Note note = new Note(
                    title,
                    content,
                    System.currentTimeMillis()
            );

            noteViewModel.insert(note);

            Toast.makeText(this,
                    "Note Saved",
                    Toast.LENGTH_SHORT).show();

        } else {

            Note note = new Note(
                    title,
                    content,
                    System.currentTimeMillis()
            );

            note.setId(noteId);

            noteViewModel.update(note);

            Toast.makeText(this,
                    "Note Updated",
                    Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
