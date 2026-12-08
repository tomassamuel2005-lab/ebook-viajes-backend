package cl.viajes.ebook.controller;

import cl.viajes.ebook.model.DetalleOrden;
import cl.viajes.ebook.model.Orden;
import cl.viajes.ebook.repository.OrdenRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
@CrossOrigin(origins = "http://localhost:5173")
public class OrdenController {

    private final OrdenRepository ordenRepository;

    public OrdenController(OrdenRepository ordenRepository) {
        this.ordenRepository = ordenRepository;
    }

    @GetMapping
    public List<Orden> listarTodas() {
        return ordenRepository.findAll();
    }

    @GetMapping("/usuario/{email}")
    public List<Orden> listarPorUsuario(@PathVariable String email) {
        return ordenRepository.findByUsuarioEmailOrderByFechaCompraDesc(email);
    }

    @PostMapping
    public ResponseEntity<Orden> crearOrden(@RequestBody Orden orden) {
        if (orden.getDetalles() != null) {
            for (DetalleOrden detalle : orden.getDetalles()) {
                detalle.setOrden(orden);
            }
        }
        return ResponseEntity.ok(ordenRepository.save(orden));
    }
}