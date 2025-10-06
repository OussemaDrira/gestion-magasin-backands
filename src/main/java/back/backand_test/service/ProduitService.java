package back.backand_test.service;

import back.backand_test.dao.ProduitRepository;
import back.backand_test.dto.ProduitDTO;
import back.backand_test.entity.Emplacement;
import back.backand_test.entity.Produit;
import back.backand_test.mapper.ProduitMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProduitService {
@Autowired
    private final ProduitRepository produitRepository;
@Autowired
    private final ProduitMapper produitMapper;
@Autowired
    private final EmplacementService emplacementService;

    public List<ProduitDTO> getAllProduits() {
        return produitMapper.toDTOList(produitRepository.findAll());
    }

    public List<ProduitDTO> getProduitsByEmplacementId(Long emplacementId) {
        return produitMapper.toDTOList(produitRepository.findByEmplacementId(emplacementId));
    }

    public ProduitDTO getProduitById(Long id) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));
        return produitMapper.toDTO(produit);
    }

    public ProduitDTO createProduit(ProduitDTO produitDTO) {
        Emplacement emplacement = emplacementService.getEmplacementEntityById(produitDTO.getEmplacementId());

        Produit produit = produitMapper.toEntity(produitDTO);
        produit.setEmplacement(emplacement);

        Produit savedProduit = produitRepository.save(produit);
        return produitMapper.toDTO(savedProduit);
    }

    public ProduitDTO updateProduit(Long id, ProduitDTO produitDTO) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id : " + id));

        Emplacement emplacement = emplacementService.getEmplacementEntityById(produitDTO.getEmplacementId());

        produitMapper.updateEntityFromDTO(produitDTO, produit);
        produit.setEmplacement(emplacement);

        Produit updatedProduit = produitRepository.save(produit);
        return produitMapper.toDTO(updatedProduit);
    }

    public void deleteProduit(Long id) {
        if (!produitRepository.existsById(id)) {
            throw new RuntimeException("Produit non trouvé avec l'id : " + id);
        }
        produitRepository.deleteById(id);
    }
}