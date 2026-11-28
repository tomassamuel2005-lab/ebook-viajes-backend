package cl.viajes.ebook.controller;

import cl.viajes.ebook.model.Ebook;
import cl.viajes.ebook.service.EbookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ebooks")
public class EbookController {

    private final EbookService service;

    public EbookController(EbookService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ebook> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ebook> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Ebook> crear(@Valid @RequestBody Ebook ebook) {
        Ebook guardado = service.crear(ebook);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ebook> actualizar(@PathVariable Long id, @Valid @RequestBody Ebook ebook) {
        return ResponseEntity.ok(service.actualizar(id, ebook));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}