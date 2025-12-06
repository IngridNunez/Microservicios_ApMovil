package cl.duoc.productos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Column(name = "nombre_producto", nullable = false, length = 120)
    private String nombre;

    @Size(max = 1000)
    @Column(name = "descripcion", length = 1000)
    private String descripcion;

    @NotBlank
    @Column(name = "categoria", nullable = false, length = 100)
    private String categoria;

    // ahora texto: puede almacenar "imagen20.png" o "imagen20"
    @Column(name = "imagen", nullable = true, length = 255)
    private String imagen;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    @Digits(integer = 10, fraction = 2)
    @Column(name = "precio_pequeno", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioPequeno;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    @Digits(integer = 10, fraction = 2)
    @Column(name = "precio_mediano", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioMediano;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    @Digits(integer = 10, fraction = 2)
    @Column(name = "precio_grande", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioGrande;
}

