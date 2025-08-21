package cafe_commerce.cafe_alturas.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cafe_commerce.cafe_alturas.Entities.Presentacion;

public interface PresentacionRepository extends JpaRepository<Presentacion, Long> {
    Optional<Presentacion> findBySku(String sku);
}
