package com.dylan.cruz.productos.validations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Arrays;
import java.util.List;

public class CategoriaValidator implements ConstraintValidator<CategoriaValida, String> {

    private final List<String> categoriasValidas = Arrays.asList("ELECTRONICA", "ROPA", "ALIMENTOS");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            return false; // La validación @NotBlank ya debería cubrir nulos y vacíos
        }
        return categoriasValidas.contains(value.toUpperCase());
    }
}
