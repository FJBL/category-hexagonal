package mx.com.categoria.infrastructure.adapter.out.persistence;

import mx.com.categoria.entity.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryJpaRepository extends JpaRepository<CategoriaEntity, Long> {
}
