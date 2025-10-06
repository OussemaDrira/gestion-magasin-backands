package back.backand_test.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "magasin")
@Builder
public class Magasin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String adresse;
    private LocalDate dateOuverture;
    @OneToMany(mappedBy = "magasin", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Emplacement> emplacements = new ArrayList<>();
}
