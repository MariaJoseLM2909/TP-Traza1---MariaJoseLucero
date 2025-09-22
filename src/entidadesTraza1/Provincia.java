package entidadesTraza1;


import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder
public class Provincia {
    private Long id;
    private String nombre;

    @Builder.Default
    private Set<entidadesTraza1.Localidad> localidades = new HashSet<>();
    private entidadesTraza1.Pais pais;


}
