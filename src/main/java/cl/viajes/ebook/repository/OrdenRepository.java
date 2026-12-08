package cl.viajes.ebook.repository;

import cl.viajes.ebook.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrdenRepository extends JpaRepository<Orden, Long> {
    List<Orden> findByUsuarioEmailOrderByFechaCompraDesc(String usuarioEmail);
}