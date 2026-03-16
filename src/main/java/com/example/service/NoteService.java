package com.example.service;

import com.example.entity.Note;
import com.example.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    public List<Note> findAll() {
        return noteRepository.findAll();
    }
    
    public Note findById(int id) {
        return noteRepository.findById(id).orElse(null);
    }

    public Note save(Note note) {
        return noteRepository.save(note);
    }

    public void deleteById(int id) {
        noteRepository.deleteById(id);
    }
    
    public List<Note> findByMatiereIdAndCandidatId(int matiereId, int candidatId) {
        return noteRepository.findByMatiereIdAndCandidatId(matiereId, candidatId);
    }
}