package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.AlmacenamientoProducto;
import uniandes.edu.co.proyecto.repositorio.AlmacenamientoProductoRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class AlmacenamientoProductoController {
    @Autowired
    private AlmacenamientoProductoRepository almacenamientoProductoRepository;

    @GetMapping("/almacenamientosProductos")
    public ResponseEntity<Collection<AlmacenamientoProducto>> almacenamientoProductos() {
        try {
            Collection<AlmacenamientoProducto> almacenamientoProductos = almacenamientoProductoRepository
                    .darAlmacenamientoProductos();
            return ResponseEntity.ok(almacenamientoProductos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/almacenamientosProductos/new/save")
    public ResponseEntity<String> almacenamientoProductoGuardar(
            @RequestBody AlmacenamientoProducto almacenamientoProducto) {
        try {
            almacenamientoProductoRepository.insertAlmacenamientoProducto(
                    almacenamientoProducto.getBodega().getIdBodega(),
                    almacenamientoProducto.getProducto().getCodigoBarras(),
                    almacenamientoProducto.getCostoPromedioProducto(),
                    almacenamientoProducto.getcapacidadBodProd(), almacenamientoProducto.getPuntoReorden());
            return new ResponseEntity<>("Almacenamiento Producto creado existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear el almacenamiento Producto", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    // @PostMapping("/almacenamientosProductos/{idAlmacenamientoProducto}/edit/save")
    // public ResponseEntity<String> almacenamientoProductoEditarGuardar(
    // @PathVariable("idAlmacenamientoProducto") int idAlmacenamientoProducto,
    // @RequestBody AlmacenamientoProducto almacenamientoProducto) {
    // try {
    // almacenamientoProductoRepository.actualizarAlmacenamientoProducto(idAlmacenamientoProducto,
    // almacenamientoProducto.getBodega().getNombre(),
    // almacenamientoProducto.getProducto().getNombre(),
    // almacenamientoProducto.getCostoPromedioProducto(),
    // almacenamientoProducto.getcapacidadBodProd(),
    // almacenamientoProducto.getPuntoReorden());
    // return new ResponseEntity<>("AlmacenamientoProducto actualizado
    // existosamente", HttpStatus.OK);
    // } catch (Exception e) {
    // return new ResponseEntity<>("Error al actualizar el almacenamientoProducto",
    // HttpStatus.INTERNAL_SERVER_ERROR);
    // }

    // }

    @GetMapping("/almacenamientosProductos/{idAlmacenamientoProducto}/delete")
    public ResponseEntity<String> almacenamientoProductoEliminar(
            @PathVariable("idAlmacenamientoProducto") int idAlmacenamientoProducto) {
        try {
            almacenamientoProductoRepository.eliminarAlmacenamientoProducto(idAlmacenamientoProducto);
            return new ResponseEntity<>("AlmacenamientoProducto eliminado existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar el almacenamientoProducto",
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

}
