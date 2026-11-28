package cl.viajes.ebook.repository;

import cl.viajes.ebook.model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactoRepository extends JpaRepository<Contacto, Long> {
}