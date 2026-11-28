package org.example.artefactos_backend2.services.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.artefactos_backend2.domain.dto.request.RegistroBusquedaRequest;
import org.example.artefactos_backend2.domain.dto.response.RegistroBusquedaResponse;
import org.example.artefactos_backend2.domain.entities.RegistroBusqueda;
import org.example.artefactos_backend2.domain.entities.TipoObjeto;
import org.example.artefactos_backend2.repository.RegistroBusquedaRepository;
import org.example.artefactos_backend2.services.RegistroBusquedaService;
import org.example.artefactos_backend2.utils.mapper.RegistroBusquedaMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RegistroBusquedaServiceImpl implements RegistroBusquedaService {
    private final RegistroBusquedaRepository registroBusquedaRepository;

    @Override
    @Transactional
    public void guardarResultado(RegistroBusquedaRequest request) {
        Boolean encontrado = request.getFound() != null ? request.getFound() : false;
        LocalDateTime fecha = LocalDateTime.now();

        RegistroBusquedaMapper.toDto(
                registroBusquedaRepository.save(RegistroBusquedaMapper.toEntityCreate(
                        request,
                        fecha
                ))
        );
    }

    @Override
    public void crearRegistro(RegistroBusquedaRequest request) {
        LocalDateTime fecha = LocalDateTime.now();

        RegistroBusquedaMapper.toDto(
                registroBusquedaRepository.save(RegistroBusquedaMapper.toEntityCreate(
                        request,
                        null
                ))
        );
    }

    @Override
    public RegistroBusquedaResponse obtenerUltimoResultado(TipoObjeto tipoObjeto) {
        RegistroBusqueda ultimo = registroBusquedaRepository.findTopByFechaHoraOrderByFechaHoraDesc(tipoObjeto);

        if(ultimo == null) return null;

        return RegistroBusquedaMapper.toDto(ultimo);
    }

    @Override
    public List<RegistroBusquedaResponse> listarPorTipo(TipoObjeto tipoObjeto) {
        return registroBusquedaRepository.findByTipoObjeto(tipoObjeto).stream()
                .map(reg -> RegistroBusquedaMapper.toDto(reg))
                .toList();
    }

    @Override
    public RegistroBusquedaResponse buscarPorId(UUID id) {
        RegistroBusqueda entidad = registroBusquedaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado " + id));

        return RegistroBusquedaMapper.toDto(entidad);
    }
}
