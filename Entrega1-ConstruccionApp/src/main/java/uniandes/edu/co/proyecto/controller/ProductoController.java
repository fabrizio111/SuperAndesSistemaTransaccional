package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.repositorio.ProductoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping("/productos")
    public Collection<Producto> productos() {
        return productoRepository.darProductos();
    }

    @PostMapping("/productos/new/save")
    public ResponseEntity<String> productoGuardar(@RequestBody Producto producto) {
        try {
            productoRepository.insertProducto(producto.getNombre(), producto.getCostoBodega(),
                    producto.getPrecioUnitario(), producto.getPresentacion(), producto.getEspecificacionEmpaque(),
                    producto.getEspacioOcupado(), producto.getPesoOcupado(), producto.getFechaExpiracion(),
                    producto.getCategoria());
            return new ResponseEntity<>("Producto creado existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear el producto", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/productos/{codigoBarras}/edit/save")
    public ResponseEntity<String> productoEditarGuardar(@PathVariable("codigoBarras") String codigoBarras,
            @RequestBody Producto producto) {
        try {
            productoRepository.actualizarProducto(codigoBarras, producto.getNombre(), producto.getCostoBodega(),
                    producto.getPrecioUnitario(), producto.getPresentacion(), producto.getEspecificacionEmpaque(),
                    producto.getEspacioOcupado(), producto.getPesoOcupado(), producto.getFechaExpiracion(),
                    producto.getCategoria());
            return new ResponseEntity<>("Producto actualizado existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar el producto", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/productos/{codigoBarras}/delete")
    public ResponseEntity<String> productoEliminar(@PathVariable("codigoBarras") String codigoBarras) {
        try {
            productoRepository.eliminarProducto(codigoBarras);
            return new ResponseEntity<>("Producto eliminado existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar el producto", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
