package mx.com.categoria.infrastructure.adapter.in.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mx.com.categoria.domain.model.Category;
import mx.com.categoria.domain.port.in.CategoryServicePort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryServicePort categoryServicePort;
    private final CategoryWebMapper categoryWebMapper;

    @PostMapping
    public ResponseEntity<GenericResponse<CategoryResponse>> createCategory(@Valid @RequestBody CategoryRequest request) {
        Category category = categoryWebMapper.toDomain(request);
        Category createdCategory = categoryServicePort.createCategory(category);
        CategoryResponse response = categoryWebMapper.toResponse(createdCategory);
        return new ResponseEntity<>(GenericResponse.success(response, "Categoría creada exitosamente"), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenericResponse<CategoryResponse>> getCategoryById(@PathVariable Long id) {
        return categoryServicePort.getCategoryById(id)
                .map(categoryWebMapper::toResponse)
                .map(response -> ResponseEntity.ok(GenericResponse.success(response, "Categoría encontrada")))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(GenericResponse.error("404", "Categoría no encontrada")));
    }

    @GetMapping
    public ResponseEntity<GenericResponse<List<CategoryResponse>>> getAllCategories() {
        List<CategoryResponse> categories = categoryServicePort.getAllCategories().stream()
                .map(categoryWebMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(GenericResponse.success(categories, "Categorías recuperadas exitosamente"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GenericResponse<CategoryResponse>> updateCategory(@PathVariable Long id, @Valid @RequestBody CategoryRequest request) {
        Category category = categoryWebMapper.toDomain(request);
        Category updatedCategory = categoryServicePort.updateCategory(id, category);
        CategoryResponse response = categoryWebMapper.toResponse(updatedCategory);
        return ResponseEntity.ok(GenericResponse.success(response, "Categoría actualizada exitosamente"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GenericResponse<Void>> deleteCategory(@PathVariable Long id) {
        categoryServicePort.deleteCategory(id);
        return ResponseEntity.ok(GenericResponse.success(null, "Categoría eliminada exitosamente"));
    }
}