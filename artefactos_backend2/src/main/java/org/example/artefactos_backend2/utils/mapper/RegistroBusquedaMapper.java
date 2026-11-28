package org.example.artefactos_backend2.utils.mapper;

import org.example.artefactos_backend2.domain.dto.request.RegistroBusquedaRequest;
import org.example.artefactos_backend2.domain.dto.response.RegistroBusquedaResponse;
import org.example.artefactos_backend2.domain.entities.RegistroBusqueda;

import java.time.LocalDateTime;

public class RegistroBusquedaMapper {
    public static RegistroBusquedaResponse toDto(RegistroBusqueda registroBusqueda){
        return RegistroBusquedaResponse.builder()
                .idRegistro(registroBusqueda.getIdRegistro())
                .dateTime(registroBusqueda.getFechaHora())
                .encontrado(registroBusqueda.getEncontrado())
                .objectType(registroBusqueda.getTipoObjeto())
                .build();
    }

    public static RegistroBusqueda toEntityCreate(RegistroBusquedaRequest registroBusquedaRequest, LocalDateTime fecha){
        return RegistroBusqueda.builder()
                .encontrado(registroBusquedaRequest.getFound())
                .tipoObjeto(registroBusquedaRequest.getObjectType())
                .fechaHora(fecha)
                .build();
    }
}
