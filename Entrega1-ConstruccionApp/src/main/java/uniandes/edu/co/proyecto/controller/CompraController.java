package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.Compra;
import uniandes.edu.co.proyecto.repositorio.CompraRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class CompraController {
    @Autowired
    private CompraRepository compraRepository;

    @GetMapping("/compras")
    public ResponseEntity<Collection<Compra>> compras() {
        try {
            Collection<Compra> compras = compraRepository.darCompras();
            return ResponseEntity.ok(compras);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/compras/new/save")
    public ResponseEntity<String> compraGuardar(@RequestBody Compra compra) {
        try {
            compraRepository.insertCompra(compra.getCantidadProd(), compra.getPrecioProd());
            return new ResponseEntity<>("Compra creada existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear la compra", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/compras/{id_compra}/edit/save")
    public ResponseEntity<String> compraEditarGuardar(@PathVariable("id_compra") int id_compra,
            @RequestBody Compra compra) {
        try {
            compraRepository.actualizarCompra(id_compra, compra.getCantidadProd(), compra.getPrecioProd());
            return new ResponseEntity<>("Compra actualizada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar la compra", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/compras/{id_compra}/delete")
    public ResponseEntity<String> compraEliminar(@PathVariable("id_compra") int id_compra) {
        try {
            compraRepository.eliminarCompra(id_compra);
            return new ResponseEntity<>("Compra eliminada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar la compra", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
