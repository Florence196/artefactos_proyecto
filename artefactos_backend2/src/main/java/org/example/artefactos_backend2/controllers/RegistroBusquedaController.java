package org.example.artefactos_backend2.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.artefactos_backend2.domain.dto.request.CreateRegistroBusquedaRequest;
import org.example.artefactos_backend2.domain.dto.request.UpdateRegistroBusquedaRequest;
import org.example.artefactos_backend2.domain.dto.response.GeneralResponse;
import org.example.artefactos_backend2.domain.entities.TipoObjeto;
import org.example.artefactos_backend2.services.RegistroBusquedaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static org.example.artefactos_backend2.utils.Constants.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(API+REGISTRO_BUSQUEDA)
public class RegistroBusquedaController {
    private final RegistroBusquedaService registroBusquedaService;

    @PostMapping(CREATE)
    public ResponseEntity<GeneralResponse> createBusqueda(@Valid @RequestBody CreateRegistroBusquedaRequest createRegistroBusquedaRequest){
        registroBusquedaService.crearRegistro(createRegistroBusquedaRequest);

        return GeneralResponse.builder()
                .message(ENTITY_REGISTRO_Registro+CREATED)
                .status(HttpStatus.CREATED)
                .build()
                .getResponse();
    }

    @GetMapping(GET_ALL)
    public ResponseEntity<GeneralResponse> getAllBusquedas() {
        return GeneralResponse.builder()
                .message(ENTITY_REGISTRO_Registro+FOUND)
                .status(HttpStatus.OK)
                .data(registroBusquedaService.getAll())
                .build()
                .getResponse();
    }

    @GetMapping(GET_ONE+BY_ID_REGISTRO)
    public ResponseEntity<GeneralResponse> getOneBusqueda(@PathVariable UUID idRegistro) {
        return GeneralResponse.builder()
                .message(ENTITY_REGISTRO_Registro+FOUND)
                .status(HttpStatus.OK)
                .data(registroBusquedaService.getOne(idRegistro))
                .build()
                .getResponse();
    }

    @GetMapping(GET_ONE)
    public ResponseEntity<GeneralResponse> getLastOneBusqueda() {
        return GeneralResponse.builder()
                .message(ENTITY_REGISTRO_Registro+FOUND)
                .status(HttpStatus.OK)
                .data(registroBusquedaService.getLastOne())
                .build()
                .getResponse();
    }

    @PutMapping(UPDATE)
    public ResponseEntity<GeneralResponse> updateReview(@Valid @RequestBody UpdateRegistroBusquedaRequest updateReviewRequest) {
        registroBusquedaService.guardarResultado(updateReviewRequest);

        return GeneralResponse.builder()
                .message(ENTITY_REGISTRO_Registro+UPDATED)
                .status(HttpStatus.OK)
                .build()
                .getResponse();
    }

    @DeleteMapping(DELETE+BY_ID_REGISTRO)
    public ResponseEntity<GeneralResponse> borrarRegistro(@PathVariable UUID idRegistro) {
        registroBusquedaService.borrarRegistro(idRegistro);
        return GeneralResponse.builder()
                .message(ENTITY_REGISTRO_Registro+DELETED)
                .status(HttpStatus.OK)
                .build()
                .getResponse();
    }
}
