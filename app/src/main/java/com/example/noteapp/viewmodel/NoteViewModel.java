package com.example.noteapp.viewmodel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.noteapp.database.Note;
import com.example.noteapp.database.NoteDatabase;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NoteViewModel extends AndroidViewModel {

    private LiveData<List<Note>> allNotes;
    private ExecutorService executorService;

    public NoteViewModel(Application application) {
        super(application);

        executorService = Executors.newSingleThreadExecutor();

        allNotes = NoteDatabase
                .getInstance(application)
                .noteDao()
                .getAllNotes();
    }

    public LiveData<List<Note>> getAllNotes() {
        return allNotes;
    }

    public void insert(Note note) {

        executorService.execute(() ->
                NoteDatabase.getInstance(getApplication())
                        .noteDao()
                        .insert(note));
    }

    public void update(Note note) {

        executorService.execute(() ->
                NoteDatabase.getInstance(getApplication())
                        .noteDao()
                        .update(note));
    }

    public void delete(Note note) {

        executorService.execute(() ->
                NoteDatabase.getInstance(getApplication())
                        .noteDao()
                        .delete(note));
    }
}
