package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import uniandes.edu.co.proyecto.modelo.Enumeraciones;
import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.repositorio.OrdenCompraRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class OrdenCompraController {

    @Autowired
    private OrdenCompraRepository ordenCompraRepository;

    @GetMapping("/ordenesCompras")
    public String ordenesCompras(Model model) {
        try {
            Collection<OrdenCompra> ordenesCompras = ordenCompraRepository.darOrdenesCompra();
            model.addAttribute("ordenesCompras", ordenesCompras);
            return "ordenesCompras";
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener las ordenes de compra");
            return "errorListado";
        }
    }

    @PostMapping("/ordenesCompras/new/save")
    public ResponseEntity<String> ordenCompraGuardar(@RequestBody OrdenCompra ordenCompra) {
        try {
            // Establecer el estado de la orden de compra a "Vigente"
            ordenCompra.setEstado(Enumeraciones.EstadosOrden.VIGENTE);

            // Insertar la orden de compra en la base de datos
            ordenCompraRepository.insertOrdenCompra(ordenCompra.getFecha_creacion(),
                                                    ordenCompra.getFecha_entrega(),
                                                    ordenCompra.getEstado().toString(),
                                                    ordenCompra.getSucursal_asociada().getIdSucursal(),
                                                    ordenCompra.getProveedor_asociado().getNIT());
            return new ResponseEntity<>("Orden de compra creada existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear la orden de compra", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/ordenesCompras/{id_orden_compra}/cambioEstado")
    public ResponseEntity<String> anularOrdenCompra(@PathVariable("id_orden_compra") int id_orden_compra, 
        @RequestBody OrdenCompra ordenCompra) {
        try {
            // Verificar si la orden de compra está en estado "entregada"
            if (ordenCompra.getEstado() == Enumeraciones.EstadosOrden.ENTREGADA) {
                return new ResponseEntity<>("No se puede anular una orden de compra en estado 'entregada'", HttpStatus.BAD_REQUEST);
            }

            // Establecer el estado de la orden de compra a "Anulada"
            ordenCompra.setEstado(Enumeraciones.EstadosOrden.ANULADA);

            // Actualizar la orden de compra en la base de datos
            ordenCompraRepository.actualizarOrdenCompra(id_orden_compra, ordenCompra.getFecha_creacion(),
                    ordenCompra.getFecha_entrega(), ordenCompra.getEstado().toString(),
                    ordenCompra.getSucursal_asociada().getIdSucursal(), ordenCompra.getProveedor_asociado().getNIT());
            return new ResponseEntity<>("Orden de compra anulada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al anular la orden de compra", HttpStatus.INTERNAL_SERVER_ERROR);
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
