package org.example.artefactos_backend2.utils.mapper;

import org.example.artefactos_backend2.domain.dto.request.CreateRegistroBusquedaRequest;
import org.example.artefactos_backend2.domain.dto.request.UpdateRegistroBusquedaRequest;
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

    public static RegistroBusqueda toEntityCreate(CreateRegistroBusquedaRequest createRegistroBusquedaRequest, LocalDateTime fecha){
        return RegistroBusqueda.builder()
                .encontrado(createRegistroBusquedaRequest.getFound())
                .tipoObjeto(createRegistroBusquedaRequest.getObjectType())
                .fechaHora(fecha)
                .build();
    }

    public static RegistroBusqueda toEntity(UpdateRegistroBusquedaRequest updateRegistroBusquedaRequest, LocalDateTime fecha){
        return RegistroBusqueda.builder()
                .idRegistro(updateRegistroBusquedaRequest.getIdRegistro())
                .encontrado(updateRegistroBusquedaRequest.getFound())
                .tipoObjeto(updateRegistroBusquedaRequest.getObjectType())
                .fechaHora(fecha)
                .build();
    }
}
