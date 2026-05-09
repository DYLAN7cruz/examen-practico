package com.dylan.cruz.productos.service;

import com.dylan.cruz.productos.dto.ProductoDTO;
import java.util.List;
import java.util.UUID;

public interface ProductoService {
    List<ProductoDTO> listarTodos();
    ProductoDTO obtenerPorId(UUID id);
    ProductoDTO crear(ProductoDTO dto);
}
