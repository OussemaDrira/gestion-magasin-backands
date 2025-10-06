package back.backand_test.controlleur;

import back.backand_test.dto.ProduitDTO;
import back.backand_test.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProduitController {
@Autowired
    private final ProduitService produitService;

    @GetMapping
    public ResponseEntity<List<ProduitDTO>> getAllProduits() {
        return ResponseEntity.ok(produitService.getAllProduits());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProduitDTO> getProduitById(@PathVariable Long id) {
        return ResponseEntity.ok(produitService.getProduitById(id));
    }

    @GetMapping("/emplacement/{emplacementId}")
    public ResponseEntity<List<ProduitDTO>> getProduitsByEmplacementId(@PathVariable Long emplacementId) {
        return ResponseEntity.ok(produitService.getProduitsByEmplacementId(emplacementId));
    }

    @PostMapping
    public ResponseEntity<ProduitDTO> createProduit( @RequestBody ProduitDTO produitDTO) {
        return new ResponseEntity<>(produitService.createProduit(produitDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProduitDTO> updateProduit(@PathVariable Long id,
                                                     @RequestBody ProduitDTO produitDTO) {
        return ResponseEntity.ok(produitService.updateProduit(id, produitDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduit(@PathVariable Long id) {
        produitService.deleteProduit(id);
        return ResponseEntity.noContent().build();
    }
}