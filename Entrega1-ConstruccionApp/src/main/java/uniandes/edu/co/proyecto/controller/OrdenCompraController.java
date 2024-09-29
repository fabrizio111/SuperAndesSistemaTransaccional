package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.repositorio.OrdenCompraRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class OrdenCompraController {

    @Autowired
    private OrdenCompraRepository ordenCompraRepository;

    @GetMapping("/ordenesCompras")
    public ResponseEntity<Collection<OrdenCompra>> ordenesCompra() {
        try {
            Collection<OrdenCompra> ordenescompra = ordenCompraRepository.darOrdenesCompra();
            return ResponseEntity.ok(ordenescompra);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/ordenesCompras/new/save")
    public ResponseEntity<String> ordenCompraGuardar(@RequestBody OrdenCompra ordenCompra) {
        try {
            ordenCompraRepository.insertOrdenCompra(ordenCompra.getFecha_creacion(), ordenCompra.getFecha_entrega(),
                    ordenCompra.getEstado(), ordenCompra.getSucursal_asociada(), ordenCompra.getProveedor_asociado());
            return new ResponseEntity<>("Orden de compra creada existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear la orden de compra", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/ordenesCompras/{id_orden_compra}/edit/save")
    public ResponseEntity<String> ordenCompraEditarGuardar(@PathVariable("id_orden_compra") int id_orden_compra,
            @RequestBody OrdenCompra ordenCompra) {
        try {
            ordenCompraRepository.actualizarOrdenCompra(id_orden_compra, ordenCompra.getFecha_creacion(),
                    ordenCompra.getFecha_entrega(), ordenCompra.getEstado().toString(),
                    ordenCompra.getSucursal_asociada().toString(), ordenCompra.getProveedor_asociado().toString());
            return new ResponseEntity<>("Orden de compra actualizada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar la orden de compra", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/ordenesCompras/{id_orden_compra}/delete")
    public ResponseEntity<String> ordenCompraEliminar(@PathVariable("id_orden_compra") int id_orden_compra) {
        try {
            ordenCompraRepository.eliminarOrdenCompra(id_orden_compra);
            return new ResponseEntity<>("Orden de compra eliminada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar la orden de compra", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
