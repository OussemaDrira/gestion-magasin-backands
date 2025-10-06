package back.backand_test.controlleur;

import back.backand_test.dto.EmplacementDTO;
import back.backand_test.dto.MagasinDTO;
import back.backand_test.service.EmplacementService;
import back.backand_test.service.MagasinService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/magasins")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class MagasinController {
    @Autowired
    private final MagasinService magasinService;
    @Autowired
    private final EmplacementService emplacementService;

    @GetMapping
    public ResponseEntity<List<MagasinDTO>> getAllMagasins() {
        return ResponseEntity.ok(magasinService.getAllMagasins());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MagasinDTO> getMagasinById(@PathVariable Long id) {
        return ResponseEntity.ok(magasinService.getMagasinById(id));
    }

    @GetMapping("/{id}/emplacements")
    public ResponseEntity<List<EmplacementDTO>> getEmplacementsByMagasinId(@PathVariable Long id) {
        return ResponseEntity.ok(emplacementService.getEmplacementsByMagasinId(id));
    }

    @PostMapping
    public ResponseEntity<MagasinDTO> createMagasin(@Valid @RequestBody MagasinDTO magasinDTO) {
        return new ResponseEntity<>(magasinService.createMagasin(magasinDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MagasinDTO> updateMagasin(@PathVariable Long id,
                                                    @Valid @RequestBody MagasinDTO magasinDTO) {
        return ResponseEntity.ok(magasinService.updateMagasin(id, magasinDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMagasin(@PathVariable Long id) {
        magasinService.deleteMagasin(id);
        return ResponseEntity.noContent().build();
    }
}
