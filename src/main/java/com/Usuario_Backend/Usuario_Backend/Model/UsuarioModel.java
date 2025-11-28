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

    @NotBlank
    @Column(name = "password", nullable = false, length = 100)
    private String password;

    @NotNull
    @Digits(integer = 9, fraction = 0)
    @Column(name = "telefono", nullable = false)
    private Long telefono;

    @Column(name = "direccion", length = 255)
    private String direccion;
}
