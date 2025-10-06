package back.backand_test.mapper;

import back.backand_test.dto.MagasinDTO;
import back.backand_test.entity.Magasin;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MagasinMapper {

    MagasinDTO toDTO(Magasin magasin);

    Magasin toEntity(MagasinDTO magasinDTO);

    List<MagasinDTO> toDTOList(List<Magasin> magasins);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(MagasinDTO dto, @MappingTarget Magasin magasin);
}
