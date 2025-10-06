package back.backand_test.service;

import back.backand_test.dao.MagasinRepository;
import back.backand_test.dto.MagasinDTO;
import back.backand_test.entity.Magasin;
import back.backand_test.mapper.MagasinMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class MagasinService {
@Autowired
    private final MagasinRepository magasinRepository;
@Autowired
    private final MagasinMapper magasinMapper;

    public List<MagasinDTO> getAllMagasins() {
        return magasinMapper.toDTOList(magasinRepository.findAll());
    }

    public MagasinDTO getMagasinById(Long id) {
        Magasin magasin = magasinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Magasin non trouvé avec l'id : " + id));
        return magasinMapper.toDTO(magasin);
    }

    public Magasin getMagasinEntityById(Long id) {
        return magasinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Magasin non trouvé avec l'id : " + id));
    }

    public MagasinDTO createMagasin(MagasinDTO magasinDTO) {
        Magasin magasin = magasinMapper.toEntity(magasinDTO);
        Magasin savedMagasin = magasinRepository.save(magasin);
        return magasinMapper.toDTO(savedMagasin);
    }

    public MagasinDTO updateMagasin(Long id, MagasinDTO magasinDTO) {
        Magasin magasin = magasinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Magasin non trouvé avec l'id : " + id));

        magasinMapper.updateEntityFromDTO(magasinDTO, magasin);
        Magasin updatedMagasin = magasinRepository.save(magasin);
        return magasinMapper.toDTO(updatedMagasin);
    }

    public void deleteMagasin(Long id) {
        if (!magasinRepository.existsById(id)) {
            throw new RuntimeException("Magasin non trouvé avec l'id : " + id);
        }
        magasinRepository.deleteById(id);
    }
}
