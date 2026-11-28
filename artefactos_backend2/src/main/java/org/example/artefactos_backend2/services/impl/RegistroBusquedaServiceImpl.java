package org.example.artefactos_backend2.services.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.artefactos_backend2.domain.dto.request.CreateRegistroBusquedaRequest;
import org.example.artefactos_backend2.domain.dto.request.UpdateRegistroBusquedaRequest;
import org.example.artefactos_backend2.domain.dto.response.RegistroBusquedaResponse;
import org.example.artefactos_backend2.domain.entities.RegistroBusqueda;
import org.example.artefactos_backend2.domain.entities.TipoObjeto;
import org.example.artefactos_backend2.exception.RegistroNotFoundException;
import org.example.artefactos_backend2.repository.RegistroBusquedaRepository;
import org.example.artefactos_backend2.services.RegistroBusquedaService;
import org.example.artefactos_backend2.utils.mapper.RegistroBusquedaMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.example.artefactos_backend2.utils.Constants.*;

@Service
@RequiredArgsConstructor
public class RegistroBusquedaServiceImpl implements RegistroBusquedaService {
    private final RegistroBusquedaRepository registroBusquedaRepository;

    @Override
    @Transactional
    public void guardarResultado(UpdateRegistroBusquedaRequest request) {
        RegistroBusqueda registroBusqueda = registroBusquedaRepository.findById(request.getIdRegistro())
                .orElseThrow(() -> new RegistroNotFoundException(ENTITY_REGISTRO_Registro+NOT_FOUND));

        LocalDateTime fecha = LocalDateTime.now();
        registroBusqueda.setFechaHora(fecha);

        if(request.getFound()){
            registroBusqueda.setEncontrado(request.getFound());
        }

        registroBusquedaRepository.save(registroBusqueda);
    }

    @Override
    public void crearRegistro(CreateRegistroBusquedaRequest request) {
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

        if(ultimo == null)
            throw new RegistroNotFoundException(ENTITY_REGISTRO_Registro+NOT_FOUND);

        return RegistroBusquedaMapper.toDto(ultimo);
    }

    @Override
    public List<RegistroBusquedaResponse> listarPorTipo(TipoObjeto tipoObjeto) {
        List<RegistroBusquedaResponse> registro = registroBusquedaRepository.findByTipoObjeto(tipoObjeto).stream()
                .map(reg -> RegistroBusquedaMapper.toDto(reg))
                .toList();

        if(registro.isEmpty())
            throw new RegistroNotFoundException(ENTITY_REGISTRO_Registro+NOT_FOUND);

        return registro;
    }

    @Override
    public RegistroBusquedaResponse buscarPorId(UUID id) {
        RegistroBusqueda entidad = registroBusquedaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado " + id));

        return RegistroBusquedaMapper.toDto(entidad);
    }

    @Override
    @Transactional
    public void borrarRegistro(UUID id) {
        registroBusquedaRepository.findById(id)
                .orElseThrow(() -> new RegistroNotFoundException(ENTITY_REGISTRO_Registro+NOT_FOUND));

        registroBusquedaRepository.deleteById(id);
    }
}
