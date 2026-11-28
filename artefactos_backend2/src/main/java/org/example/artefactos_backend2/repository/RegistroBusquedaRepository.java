package org.example.artefactos_backend2.repository;

import org.example.artefactos_backend2.domain.entities.RegistroBusqueda;
import org.example.artefactos_backend2.domain.entities.TipoObjeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RegistroBusquedaRepository extends JpaRepository<RegistroBusqueda, UUID> {
    List<RegistroBusqueda> findByTipoObjeto(TipoObjeto tipoObjeto);

    RegistroBusqueda findTopByFechaHoraOrderByFechaHoraDesc(TipoObjeto tipoObjeto);
}
