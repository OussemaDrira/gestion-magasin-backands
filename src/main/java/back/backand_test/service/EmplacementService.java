package back.backand_test.service;

import back.backand_test.dao.EmplacementRepository;
import back.backand_test.dto.EmplacementDTO;
import back.backand_test.entity.Emplacement;
import back.backand_test.entity.Magasin;
import back.backand_test.mapper.EmplacementMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class EmplacementService {
@Autowired
    private final EmplacementRepository emplacementRepository;
@Autowired
    private final EmplacementMapper emplacementMapper;
@Autowired
    private final MagasinService magasinService;

    public List<EmplacementDTO> getAllEmplacements() {
        return emplacementMapper.toDTOList(emplacementRepository.findAll());
    }

    public List<EmplacementDTO> getEmplacementsByMagasinId(Long magasinId) {
        return emplacementMapper.toDTOList(emplacementRepository.findByMagasinId(magasinId));
    }

    public EmplacementDTO getEmplacementById(Long id) {
        Emplacement emplacement = emplacementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emplacement non trouvé avec l'id : " + id));
        return emplacementMapper.toDTO(emplacement);
    }

    public Emplacement getEmplacementEntityById(Long id) {
        return emplacementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emplacement non trouvé avec l'id : " + id));
    }

    public EmplacementDTO createEmplacement(EmplacementDTO emplacementDTO) {
        Magasin magasin = magasinService.getMagasinEntityById(emplacementDTO.getMagasinId());

        Emplacement emplacement = emplacementMapper.toEntity(emplacementDTO);
        emplacement.setMagasin(magasin);

        Emplacement savedEmplacement = emplacementRepository.save(emplacement);
        return emplacementMapper.toDTO(savedEmplacement);
    }

    public EmplacementDTO updateEmplacement(Long id, EmplacementDTO emplacementDTO) {
        Emplacement emplacement = emplacementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emplacement non trouvé avec l'id : " + id));

        Magasin magasin = magasinService.getMagasinEntityById(emplacementDTO.getMagasinId());

        emplacementMapper.updateEntityFromDTO(emplacementDTO, emplacement);
        emplacement.setMagasin(magasin);

        Emplacement updatedEmplacement = emplacementRepository.save(emplacement);
        return emplacementMapper.toDTO(updatedEmplacement);
    }

    public void deleteEmplacement(Long id) {
        if (!emplacementRepository.existsById(id)) {
            throw new RuntimeException("Emplacement non trouvé avec l'id : " + id);
        }
        emplacementRepository.deleteById(id);
    }
}
