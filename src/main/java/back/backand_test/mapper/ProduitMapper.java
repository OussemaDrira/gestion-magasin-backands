package back.backand_test.mapper;

import back.backand_test.dto.ProduitDTO;
import back.backand_test.entity.Produit;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProduitMapper {

    @Mapping(source = "emplacement.id", target = "emplacementId")
    ProduitDTO toDTO(Produit produit);

    @Mapping(source = "emplacementId", target = "emplacement.id")
    Produit toEntity(ProduitDTO produitDTO);

    List<ProduitDTO> toDTOList(List<Produit> produits);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "emplacement", ignore = true)
    void updateEntityFromDTO(ProduitDTO dto, @MappingTarget Produit produit);
}