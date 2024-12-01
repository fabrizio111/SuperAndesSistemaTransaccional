package uniandes.edu.co.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.demo.modelo.OrdenCompra;
import uniandes.edu.co.demo.repository.OrdenCompraRepository;

@RestController
@RequestMapping("/ordenescompra")
public class OrdenCompraController {

    @Autowired
    private OrdenCompraRepository ordenCompraRepository;

    // Crear una nueva orden compra
    @PostMapping("/new/save")
    public ResponseEntity<String> crearOrdenCompra(@RequestBody OrdenCompra ordenCompra) {
        try {
            ordenCompraRepository.save(ordenCompra);
            return new ResponseEntity<>("Orden de compra creada exitosamente", HttpStatus.CREATED);
        } catch (Exception e) {;
            return new ResponseEntity<>("Error al crear la orden de compra: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Actualizar una orden compra existente
    @PostMapping("/{id}/edit/save")
    public ResponseEntity<String> actualizarOrdenCompra(@PathVariable("id") int id, @RequestBody OrdenCompra ordenCompra) {
        try {
            ordenCompraRepository.actualizarOrdenCompra(
                id,
                ordenCompra.getFecha_creacion(),
                ordenCompra.getFecha_esperada(),
                ordenCompra.getFecha_entrega(),
                ordenCompra.getEstado(),
                ordenCompra.getDetalle(),
                ordenCompra.getProveedor()
            );
            return new ResponseEntity<>("Orden de compra actualizada exitosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar la orden de compra: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Obtener todas las ordenes compras
    @GetMapping("")
    public ResponseEntity<List<OrdenCompra>> obtenerTodasLasOrdenesDeCompra() {
        try {
            List<OrdenCompra> ordenescompra = ordenCompraRepository.buscarTodasLasOrdenesDeCompra();
            return ResponseEntity.ok(ordenescompra);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Obtener una orden compra por ID
    @GetMapping("/{id}")
    public ResponseEntity<List<OrdenCompra>> obtenerOrdenCompraPorId(@PathVariable("id") int id) {
        try {
            List<OrdenCompra> ordenesCompra = ordenCompraRepository.buscarPorId(id);
            if (ordenesCompra != null && !ordenesCompra.isEmpty()) {
                return ResponseEntity.ok(ordenesCompra);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // Eliminar una orden compra por su ID
    @DeleteMapping("/{id}/delete")
    public ResponseEntity<String> eliminarOrdenCompra(@PathVariable("id") int id) {
        try {
            ordenCompraRepository.eliminarOrdenCompraPorId(id);
            return new ResponseEntity<>("Orden de compra eliminada exitosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar la orden de compra: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
