package com.dylan.cruz.usuarios.mapper;

import com.dylan.cruz.usuarios.dto.UsuarioRequestDTO;
import com.dylan.cruz.usuarios.dto.UsuarioResponseDTO;
import com.dylan.cruz.usuarios.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toEntity(UsuarioRequestDTO dto) {
        return Usuario.builder()
                .nombres(dto.getNombres())
                .apellidos(dto.getApellidos())
                .fechaNacimiento(dto.getFechaNacimiento())
                .genero(dto.getGenero())
                .status(dto.getStatus())
                .email(dto.getEmail())
                .build();
    }

    public UsuarioResponseDTO toResponseDTO(Usuario usuario) {
        return UsuarioResponseDTO.builder()
                .id(usuario.getId())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .fechaNacimiento(usuario.getFechaNacimiento())
                .genero(usuario.getGenero())
                .status(usuario.getStatus())
                .email(usuario.getEmail())
                .build();
    }

    public void updateEntityFromDTO(UsuarioRequestDTO dto, Usuario usuario) {
        usuario.setNombres(dto.getNombres());
        usuario.setApellidos(dto.getApellidos());
        usuario.setFechaNacimiento(dto.getFechaNacimiento());
        usuario.setGenero(dto.getGenero());
        usuario.setStatus(dto.getStatus());
        usuario.setEmail(dto.getEmail());
    }
}
