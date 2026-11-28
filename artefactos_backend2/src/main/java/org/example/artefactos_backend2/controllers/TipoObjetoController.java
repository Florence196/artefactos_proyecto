package org.example.artefactos_backend2.controllers;

import lombok.RequiredArgsConstructor;
import org.example.artefactos_backend2.domain.entities.TipoObjeto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

import static org.example.artefactos_backend2.utils.Constants.*;

@RestController
@RequiredArgsConstructor
@RequestMapping((API+TIPO_OBJETO))
public class TipoObjetoController {
    @GetMapping(GET_ALL)
    public ResponseEntity<List<TipoObjeto>> getAllTiposObjetos(){
        return ResponseEntity.ok(Arrays.asList(TipoObjeto.values()));
    }
}
