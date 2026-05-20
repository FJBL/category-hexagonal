package mx.com.categoria.entity;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;



@Data
@Entity
@Table(name = "category_appv")
public class CategoriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Debes especificar la categoria")
    @Pattern(regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s]+$", message = "La categoría contiene caracteres no permitidos (no se acepta código malicioso)")
    @Column(unique = true, nullable = false, length = 25)
    private String categoria;

    @NotNull(message = "Debes especificar la descripcion")
    @Pattern(regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,]+$", message = "La descripción contiene caracteres no permitidos (no se acepta código malicioso)")
    @Column(nullable = false, length = 100)
    private String descripcion;

    @Pattern(regexp = "^[A-Z_]+$", message = "El status debe contener solo letras mayúsculas y guiones bajos")
    @Column(nullable = false, length = 20)
    private String status = "ACTIVO";

    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;
}