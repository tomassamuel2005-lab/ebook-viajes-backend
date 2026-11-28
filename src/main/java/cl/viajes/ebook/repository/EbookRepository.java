package cl.viajes.ebook.repository;

import cl.viajes.ebook.model.Ebook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EbookRepository extends JpaRepository<Ebook, Long> {
}