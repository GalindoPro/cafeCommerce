package cafe_commerce.cafe_alturas.Repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import cafe_commerce.cafe_alturas.Entities.TipoCafe;

public interface TipoCafeRepository extends JpaRepository<TipoCafe, Long> {
}
