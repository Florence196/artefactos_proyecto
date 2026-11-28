package org.example.artefactos_backend2.services;

import org.example.artefactos_backend2.domain.dto.request.CreateRegistroBusquedaRequest;
import org.example.artefactos_backend2.domain.dto.request.UpdateRegistroBusquedaRequest;
import org.example.artefactos_backend2.domain.dto.response.RegistroBusquedaResponse;

import java.util.List;
import java.util.UUID;

public interface RegistroBusquedaService {
    void guardarResultado(UpdateRegistroBusquedaRequest request);
    void crearRegistro(CreateRegistroBusquedaRequest request);
    List<RegistroBusquedaResponse> getAll();
    RegistroBusquedaResponse getOne(UUID id);
    RegistroBusquedaResponse getLastOne();
    void borrarRegistro(UUID id);
}
