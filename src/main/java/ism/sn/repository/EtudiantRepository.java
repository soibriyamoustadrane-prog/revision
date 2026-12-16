package ism.sn.repository;

import java.util.List;
import java.util.Optional;

import ism.sn.Domain.Etudiant;
public interface EtudiantRepository {
    boolean insert(Etudiant nouveau);
    List<Etudiant> selectAll();
    Optional<Etudiant> selectByMatricule(String matricule);
}
