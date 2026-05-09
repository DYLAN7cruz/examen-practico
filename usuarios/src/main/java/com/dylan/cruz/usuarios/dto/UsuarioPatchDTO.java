package com.dylan.cruz.usuarios.dto;

import com.dylan.cruz.usuarios.entity.Genero;
import com.dylan.cruz.usuarios.entity.Status;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Past;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioPatchDTO {

    private String nombres;

    private String apellidos;

    @Past(message = "La fecha de nacimiento debe ser una fecha pasada")
    private LocalDate fechaNacimiento;

    private Genero genero;

    private Status status;

    @Email(message = "El email debe tener un formato válido")
    private String email;
}
