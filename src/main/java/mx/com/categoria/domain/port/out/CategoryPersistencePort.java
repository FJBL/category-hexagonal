package mx.com.categoria.domain.port.out;

import mx.com.categoria.domain.model.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryPersistencePort {
    Category save(Category category);
    Optional<Category> findById(Long id);
    List<Category> findAll();
    void deleteById(Long id);
    Category update(Category category);
}
