package org.example.artefactos_backend2.services;

import org.example.artefactos_backend2.domain.dto.request.RegistroBusquedaRequest;
import org.example.artefactos_backend2.domain.dto.response.RegistroBusquedaResponse;
import org.example.artefactos_backend2.domain.entities.RegistroBusqueda;
import org.example.artefactos_backend2.domain.entities.TipoObjeto;

import java.util.List;
import java.util.UUID;

public interface RegistroBusquedaService {
    void guardarResultado(RegistroBusquedaRequest request);
    void crearRegistro(RegistroBusquedaRequest request);
    RegistroBusquedaResponse obtenerUltimoResultado(TipoObjeto tipoObjeto);
    List<RegistroBusquedaResponse> listarPorTipo(TipoObjeto tipoObjeto);
    RegistroBusquedaResponse buscarPorId(UUID id);
}
