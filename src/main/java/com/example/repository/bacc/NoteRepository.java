package com.example.repository.bacc;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.bacc.Note;

public interface NoteRepository extends JpaRepository<Note, Integer> {
    List<Note> findByMatiereIdAndCandidatId(int idMatiere, int idCandidat);
}