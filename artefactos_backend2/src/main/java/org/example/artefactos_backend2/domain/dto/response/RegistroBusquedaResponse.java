package org.example.artefactos_backend2.domain.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.artefactos_backend2.domain.entities.TipoObjeto;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistroBusquedaResponse {
    private UUID idRegistro;
    private TipoObjeto objectType;
    private Boolean encontrado;
    private LocalDateTime dateTime;
}
