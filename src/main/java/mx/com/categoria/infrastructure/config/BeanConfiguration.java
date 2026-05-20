package mx.com.categoria.infrastructure.config;

import mx.com.categoria.application.usecase.CategoryUseCase;
import mx.com.categoria.domain.port.out.CategoryPersistencePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CategoryUseCase categoryUseCase(CategoryPersistencePort categoryPersistencePort) {
        return new CategoryUseCase(categoryPersistencePort);
    }
}
