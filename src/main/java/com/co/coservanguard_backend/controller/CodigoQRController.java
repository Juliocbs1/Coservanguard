package com.co.coservanguard_backend.controller;

import com.co.coservanguard_backend.dto.CodigoQRDTO;
import com.co.coservanguard_backend.dto.UsuarioDTO;
import com.co.coservanguard_backend.entity.CodigoQR;
import com.co.coservanguard_backend.service.CodigoQRService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/api/codigoqr")
@CrossOrigin(origins = "http://localhost:4200")
public class CodigoQRController {

    private CodigoQRService codigoQRService;

    public CodigoQRController(CodigoQRService codigoQRService) {
        this.codigoQRService = codigoQRService;
    }

    @PostMapping ("/crear-codigoqr")
    public ResponseEntity<CodigoQRDTO> crearUsuario(@RequestParam  Integer id_puesto) {
        try{
            CodigoQRDTO codigoQRDTO = new CodigoQRDTO(id_puesto);
            LocalDateTime fechaActual = LocalDateTime.now();

            String qrData= fechaActual +"@"+ codigoQRDTO.getId_puesto();
            String qrBase64 = codigoQRService.generateQrCode(qrData, 300, 300);

            codigoQRDTO.setQr(qrBase64);

            CodigoQRDTO codigoQRDTO1 =  codigoQRService.crearCodigos(codigoQRDTO);

            return ResponseEntity.status(HttpStatus.CREATED).body(codigoQRDTO1);
        }catch (Exception e){
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage() );
        }

    }

    @GetMapping("/listar-codigo")
    public ResponseEntity<List<CodigoQRDTO>> listarCodigo() {
        List<CodigoQRDTO> codigoQRDTOS = codigoQRService.listarCodigo();
        return ResponseEntity.ok().body(codigoQRDTOS);

    }
}
