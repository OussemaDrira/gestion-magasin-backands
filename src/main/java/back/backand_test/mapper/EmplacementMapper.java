package back.backand_test.mapper;

import back.backand_test.dto.EmplacementDTO;
import back.backand_test.entity.Emplacement;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmplacementMapper {

    @Mapping(source = "magasin.id", target = "magasinId")
    EmplacementDTO toDTO(Emplacement emplacement);

    @Mapping(source = "magasinId", target = "magasin.id")
    Emplacement toEntity(EmplacementDTO emplacementDTO);

    List<EmplacementDTO> toDTOList(List<Emplacement> emplacements);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "magasin", ignore = true)
    void updateEntityFromDTO(EmplacementDTO dto, @MappingTarget Emplacement emplacement);
}