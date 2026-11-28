package cl.viajes.ebook.service;

import cl.viajes.ebook.model.Contacto;
import cl.viajes.ebook.repository.ContactoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactoService {

    private final ContactoRepository repository;

    public ContactoService(ContactoRepository repository) {
        this.repository = repository;
    }

    public Contacto guardar(Contacto contacto) {
        contacto.setId(null);
        contacto.setEstado("PENDIENTE");
        return repository.save(contacto);
    }

    public List<Contacto> listar() {
        return repository.findAll();
    }

    public Contacto marcarAtendido(Long id) {
        Contacto contacto = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contacto no encontrado con ID: " + id));
        contacto.setEstado("ATENDIDO");
        return repository.save(contacto);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Contacto no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }
}