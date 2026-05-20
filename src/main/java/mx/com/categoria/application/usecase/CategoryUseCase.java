package mx.com.categoria.application.usecase;

import mx.com.categoria.domain.exception.CategoryNotFoundException;
import mx.com.categoria.domain.model.Category;
import mx.com.categoria.domain.port.in.CategoryServicePort;
import mx.com.categoria.domain.port.out.CategoryPersistencePort;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class CategoryUseCase implements CategoryServicePort {

    private final CategoryPersistencePort categoryPersistencePort;

    @Override
    public Category createCategory(Category category) {
        return categoryPersistencePort.save(category);
    }

    @Override
    public Optional<Category> getCategoryById(Long id) {
        return categoryPersistencePort.findById(id);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryPersistencePort.findAll();
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        return categoryPersistencePort.findById(id)
                .map(existingCategory -> {
                    existingCategory.setName(category.getName());
                    existingCategory.setDescription(category.getDescription());
                    existingCategory.setStatus(category.getStatus());
                    return categoryPersistencePort.update(existingCategory);
                })
                .orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + id));
    }

    @Override
    public void deleteCategory(Long id) {
        categoryPersistencePort.deleteById(id);
    }
}