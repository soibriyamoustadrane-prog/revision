package ism.sn.Domain;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter 
@Setter 
@NoArgsConstructor 
@ToString 
@Builder 
public class Note extends AbstractEntity {
    private String matiere;
    private double valeur;
    private Etudiant etudiant;

    public Note(String matiere, double valeur, Etudiant etudiant) {
        this.matiere = matiere;
        this.valeur = valeur;
        this.etudiant = etudiant;
    }
}