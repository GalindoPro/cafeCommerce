package cafe_commerce.cafe_alturas.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import cafe_commerce.cafe_alturas.Entities.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
