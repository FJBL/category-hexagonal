package mx.com.categoria.infrastructure.adapter.out.persistence;

import mx.com.categoria.domain.model.Category;
import mx.com.categoria.domain.port.out.CategoryPersistencePort;
import mx.com.categoria.entity.CategoriaEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class CategoryPersistenceAdapter implements CategoryPersistencePort {

    private final CategoryJpaRepository categoryJpaRepository;
    private final CategoryPersistenceMapper mapper;

    @Override
    public Category save(Category category) {
        CategoriaEntity entity = mapper.toEntity(category);
        CategoriaEntity savedEntity = categoryJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Category> findById(Long id) {
        return categoryJpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Category> findAll() {
        return categoryJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        categoryJpaRepository.deleteById(id);
    }

    @Override
    public Category update(Category category) {
        CategoriaEntity entity = mapper.toEntity(category);
        CategoriaEntity updatedEntity = categoryJpaRepository.save(entity);
        return mapper.toDomain(updatedEntity);
    }
}
