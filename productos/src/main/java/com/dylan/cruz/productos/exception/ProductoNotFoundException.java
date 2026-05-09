package com.dylan.cruz.productos.exception;

import java.util.UUID;

public class ProductoNotFoundException extends RuntimeException {
    public ProductoNotFoundException(UUID id) {
        super("No se encontró el producto con ID: " + id);
    }
}
