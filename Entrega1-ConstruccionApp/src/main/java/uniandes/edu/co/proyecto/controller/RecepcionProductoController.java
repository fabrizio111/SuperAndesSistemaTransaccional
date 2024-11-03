package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import uniandes.edu.co.proyecto.modelo.RecepcionProducto;
import uniandes.edu.co.proyecto.repositorio.RecepcionProductoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class RecepcionProductoController {

    @Autowired
    private RecepcionProductoRepository recepcionProductoRepository;

    @GetMapping("/recepcionesProductos")
    public String recepcionesProductos(Model model) {
        try {
            Collection<RecepcionProducto> recepcionesProductos = recepcionProductoRepository.darRecepcionProductos();
            model.addAttribute("recepcionesProductos", recepcionesProductos);
            return "recepcionesProductos";
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener las recepciones de producto");
            return "errorListado";
        }
    }

    // @PostMapping("/recepcionesProductos/new/save")
    // public ResponseEntity<String> recepcionProductoGuardar(@RequestBody RecepcionProducto recepcionProducto) {
    //     try {
    //         recepcionProductoRepository.insertRecepcionProducto(
    //                 recepcionProducto.getRecepcionProductoPK().getBodegaAsociada(),
    //                 recepcionProducto.getRecepcionProductoPK().getOrdenCompraAsociada(),
    //                 recepcionProducto.getFecha().toString());
    //         return new ResponseEntity<>("Recepcion de producto creada existosamente", HttpStatus.CREATED);
    //     } catch (Exception e) {
    //         return new ResponseEntity<>("Error al crear la recepcion de producto", HttpStatus.INTERNAL_SERVER_ERROR);
    //     }
    // }

    @PostMapping("/recepcionesProductos/{idRecepcion}/edit/save")
    public ResponseEntity<String> recepcionProductoEditarGuardar(@PathVariable("idRecepcion") int idRecepcion,
            @RequestBody RecepcionProducto recepcionProducto) {
        try {
            recepcionProductoRepository.actualizarRecepcionProducto(
                    idRecepcion,
                    recepcionProducto.getFecha().toString(),
                    recepcionProducto.getRecepcionProductoPK().getBodegaAsociada(),
                    recepcionProducto.getRecepcionProductoPK().getOrdenCompraAsociada());
            return new ResponseEntity<>("Recepcion de producto actualizada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar la recepcion de producto",
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/recepcionesProductos/{idRecepcion}/delete")
    public ResponseEntity<String> recepcionProductoEliminar(@PathVariable("idRecepcion") int idRecepcion) {
        try {
            recepcionProductoRepository.eliminarRecepcionProducto(idRecepcion);
            return new ResponseEntity<>("Recepcion de producto eliminada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar la recepcion de producto", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
