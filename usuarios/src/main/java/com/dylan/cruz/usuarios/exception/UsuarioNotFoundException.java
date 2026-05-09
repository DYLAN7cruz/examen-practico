package com.dylan.cruz.usuarios.exception;

import java.util.UUID;

public class UsuarioNotFoundException extends RuntimeException {

    public UsuarioNotFoundException(UUID id) {
        super("No se encontró el usuario con ID: " + id);
    }
}
