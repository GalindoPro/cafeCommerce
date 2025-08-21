package cafe_commerce.cafe_alturas.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import cafe_commerce.cafe_alturas.Entities.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByEstado(String estado);
}
