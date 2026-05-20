package mx.com.categoria.infrastructure.adapter.out.persistence;

import mx.com.categoria.domain.model.Category;
import mx.com.categoria.entity.CategoriaEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoryPersistenceMapper {

    public CategoriaEntity toEntity(Category category) {
        if (category == null) {
            return null;
        }
        CategoriaEntity entity = new CategoriaEntity();
        entity.setId(category.getId());
        entity.setCategoria(category.getName());
        entity.setDescripcion(category.getDescription());
        entity.setStatus(category.getStatus());
        entity.setCreatedAt(category.getCreatedAt());
        entity.setUpdatedAt(category.getUpdatedAt());
        entity.setDeletedAt(category.getDeletedAt());
        return entity;
    }

    public Category toDomain(CategoriaEntity entity) {
        if (entity == null) {
            return null;
        }
        return Category.builder()
                .id(entity.getId())
                .name(entity.getCategoria())
                .description(entity.getDescripcion())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .deletedAt(entity.getDeletedAt())
                .build();
    }
}
