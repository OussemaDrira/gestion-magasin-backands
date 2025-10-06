package back.backand_test.controlleur;

import back.backand_test.dto.EmplacementDTO;
import back.backand_test.dto.ProduitDTO;
import back.backand_test.service.EmplacementService;
import back.backand_test.service.ProduitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emplacements")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class EmplacementController {
 @Autowired
    private final EmplacementService emplacementService;
 @Autowired
    private final ProduitService produitService;

    @GetMapping
    public ResponseEntity<List<EmplacementDTO>> getAllEmplacements() {
        return ResponseEntity.ok(emplacementService.getAllEmplacements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmplacementDTO> getEmplacementById(@PathVariable Long id) {
        return ResponseEntity.ok(emplacementService.getEmplacementById(id));
    }

    @GetMapping("/{id}/produits")
    public ResponseEntity<List<ProduitDTO>> getProduitsByEmplacementId(@PathVariable Long id) {
        return ResponseEntity.ok(produitService.getProduitsByEmplacementId(id));
    }

    @GetMapping("/magasin/{magasinId}")
    public ResponseEntity<List<EmplacementDTO>> getEmplacementsByMagasinId(@PathVariable Long magasinId) {
        return ResponseEntity.ok(emplacementService.getEmplacementsByMagasinId(magasinId));
    }

    @PostMapping
    public ResponseEntity<EmplacementDTO> createEmplacement( @RequestBody EmplacementDTO emplacementDTO) {
        return new ResponseEntity<>(emplacementService.createEmplacement(emplacementDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmplacementDTO> updateEmplacement(@PathVariable Long id,
                                                             @RequestBody EmplacementDTO emplacementDTO) {
        return ResponseEntity.ok(emplacementService.updateEmplacement(id, emplacementDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmplacement(@PathVariable Long id) {
        emplacementService.deleteEmplacement(id);
        return ResponseEntity.noContent().build();
    }
}
