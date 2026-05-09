package com.dylan.cruz.productos.service.impl;

import com.dylan.cruz.productos.dto.ProductoDTO;
import com.dylan.cruz.productos.entity.Producto;
import com.dylan.cruz.productos.exception.ProductoNotFoundException;
import com.dylan.cruz.productos.repository.ProductoRepository;
import com.dylan.cruz.productos.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductoDTO> listarTodos() {
        return productoRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoDTO obtenerPorId(UUID id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        return mapToDTO(producto);
    }

    @Override
    @Transactional
    public ProductoDTO crear(ProductoDTO dto) {
        Producto producto = mapToEntity(dto);
        Producto guardado = productoRepository.save(producto);
        return mapToDTO(guardado);
    }

    // Métodos utilitarios para mapeo (sin usar un Mapper externo para mantenerlo simple)
    private ProductoDTO mapToDTO(Producto producto) {
        return ProductoDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .precio(producto.getPrecio())
                .categoria(producto.getCategoria())
                .build();
    }

    private Producto mapToEntity(ProductoDTO dto) {
        return Producto.builder()
                .nombre(dto.getNombre())
                .precio(dto.getPrecio())
                .categoria(dto.getCategoria())
                .build();
    }
}
