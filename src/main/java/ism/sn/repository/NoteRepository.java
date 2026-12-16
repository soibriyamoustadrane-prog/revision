package ism.sn.repository;

import java.util.List;

import ism.sn.Domain.Note;
public interface NoteRepository {
    boolean insert(Note nouveau);
    List<Note> selectByEtudiant(String matricule);
}
