package mx.com.categoria.infrastructure.adapter.in.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CategoryRequest {
    @NotBlank(message = "El nombre de la categoría no puede estar vacío")
    @Pattern(regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s]+$", message = "La categoría contiene caracteres no permitidos (no se acepta código malicioso)")
    private String name;
    
    @NotBlank(message = "La descripción no puede estar vacía")
    @Pattern(regexp = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,]+$", message = "La descripción contiene caracteres no permitidos (no se acepta código malicioso)")
    private String description;
    
    @Pattern(regexp = "^[A-Z_]+$", message = "El status debe contener solo letras mayúsculas y guiones bajos")
    private String status;
}