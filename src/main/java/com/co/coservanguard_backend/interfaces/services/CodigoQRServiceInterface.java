package com.co.coservanguard_backend.interfaces.services;

import com.co.coservanguard_backend.dto.CodigoQRDTO;


import java.util.List;

public interface CodigoQRServiceInterface {

    CodigoQRDTO crearCodigos(CodigoQRDTO codigoQRDTO);

    List<CodigoQRDTO> listarCodigo();
}
