package org.example.artefactos_backend2.domain.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.artefactos_backend2.domain.entities.TipoObjeto;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateRegistroBusquedaRequest {
    private UUID idRegistro;
    private TipoObjeto objectType;

    @Builder.Default
    private Boolean found = false;
}
