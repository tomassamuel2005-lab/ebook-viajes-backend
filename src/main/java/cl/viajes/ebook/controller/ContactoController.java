package cl.viajes.ebook.controller;

import cl.viajes.ebook.model.Contacto;
import cl.viajes.ebook.service.ContactoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactos")
public class ContactoController {

    private final ContactoService service;

    public ContactoController(ContactoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Contacto> guardar(@Valid @RequestBody Contacto contacto) {
        Contacto guardado = service.guardar(contacto);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @GetMapping
    public List<Contacto> listar() {
        return service.listar();
    }

    @PutMapping("/{id}/atender")
    public ResponseEntity<Contacto> marcarAtendido(@PathVariable Long id) {
        return ResponseEntity.ok(service.marcarAtendido(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}