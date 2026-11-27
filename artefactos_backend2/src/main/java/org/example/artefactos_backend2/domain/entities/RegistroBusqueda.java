package org.example.artefactos_backend2.domain.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegistroBusqueda {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idRegistro;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoObjeto tipoObjeto;

    @Column(nullable = false)
    private Boolean encontrado = false;

    @Column(nullable = false)
    private LocalDateTime fechaHora;
}
