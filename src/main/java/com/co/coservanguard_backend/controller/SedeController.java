package com.co.coservanguard_backend.controller;


import com.co.coservanguard_backend.dto.SedeClienteDTO;
import com.co.coservanguard_backend.service.SedeClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sede-cliente")
public class SedeController {

    private final SedeClienteService sedeClienteService;

    public SedeController(SedeClienteService sedeClienteService) {
        this.sedeClienteService = sedeClienteService;
    }

    @PostMapping("/crear-sede")
    public ResponseEntity<SedeClienteDTO> crearSedeCliente(@Valid @RequestBody SedeClienteDTO sedeClienteDTO) {
        SedeClienteDTO sedeClienteDTO1 = sedeClienteService.crearSedeCliente(sedeClienteDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(sedeClienteDTO1);
    }
}
