package com.dylan.cruz.usuarios.dto;

import com.dylan.cruz.usuarios.entity.Genero;
import com.dylan.cruz.usuarios.entity.Status;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponseDTO {

    private UUID id;
    private String nombres;
    private String apellidos;
    private LocalDate fechaNacimiento;
    private Genero genero;
    private Status status;
    private String email;
}
