package com.Usuario_Backend.Usuario_Backend.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Email
    @NotBlank
    @Column(name = "correo", nullable = false, unique = true, length = 150)
    private String correo;

    @Column(name = "direccion", length = 255)
    private String direccion;

    @NotBlank
    @Column(name = "clave", nullable = false, length = 100)
    private String clave;

    @Column(name = "imagen_uri", length = 512)
    private String imagenUri;
}

