package cafe_commerce.cafe_alturas.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cafe_commerce.cafe_alturas.Entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    // Ejemplo de método personalizado
    Optional<Cliente> findByCorreo(String correo);
}
