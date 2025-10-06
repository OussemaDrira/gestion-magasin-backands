package back.backand_test.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmplacementDTO {

    private Long id;

    private String nom;

    private String type;

    private Long magasinId;
}
