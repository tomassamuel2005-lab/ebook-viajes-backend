package cl.viajes.ebook.service;

import cl.viajes.ebook.model.Ebook;
import cl.viajes.ebook.repository.EbookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EbookService {

    private final EbookRepository repository;

    public EbookService(EbookRepository repository) {
        this.repository = repository;
    }

    public List<Ebook> listarTodos() {
        return repository.findAll();
    }

    public Ebook obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ebook no encontrado con ID: " + id));
    }

    public Ebook crear(Ebook ebook) {
        ebook.setId(null);
        return repository.save(ebook);
    }

    public Ebook actualizar(Long id, Ebook datos) {
        Ebook existente = obtenerPorId(id);
        existente.setTitulo(datos.getTitulo());
        existente.setDescripcion(datos.getDescripcion());
        existente.setDestino(datos.getDestino());
        existente.setPrecio(datos.getPrecio());
        existente.setImagen(datos.getImagen());
        return repository.save(existente);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Ebook no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }
}