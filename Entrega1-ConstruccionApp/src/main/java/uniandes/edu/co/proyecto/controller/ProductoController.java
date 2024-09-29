package uniandes.edu.co.proyecto.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.repositorio.ProductoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping("/productos")
    public ResponseEntity<Collection<Producto>> productos() {
        try {
            Collection<Producto> productos = productoRepository.darProductos();
            return ResponseEntity.ok(productos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/productos/consulta")
    public ResponseEntity<?> productosConsulta(@RequestParam(required=false) Float precio_min,
                                            @RequestParam(required=false) Float precio_max,
                                            @RequestParam(required=false) String fecha_expiracion_min,
                                            @RequestParam(required=false) String nombreSucursal){
        try{
            Map<String, Object> response = new HashMap<>();
            Collection<Producto> productos = new ArrayList<>();
            Collection<Producto> productosOrdenCompra = new ArrayList<>();
            if((Float.valueOf(precio_min) == null) || (nombreSucursal == null || nombreSucursal.isEmpty()) || (Float.valueOf(precio_max) == null) || (fecha_expiracion_min == null || fecha_expiracion_min.isEmpty())) {
                productos = productoRepository.darProductos();
            } else {
                productos = productoRepository.mostrarProductosCaracteristicas(precio_min, precio_max,fecha_expiracion_min,nombreSucursal);
                productosOrdenCompra = productoRepository.mostrarProductosOrdenCompra();
            }
            response.put("productosCaracteristicas", productos);
            response.put("productosOrdenCompra", productosOrdenCompra);
            return ResponseEntity.ok(response);

        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();

        }
    }

    @PostMapping("/productos/new/save")
    public ResponseEntity<String> productoGuardar(@RequestBody Producto producto) {
        try {
            productoRepository.insertProducto(producto.getNombre(), producto.getCostoBodega(),
                    producto.getPrecioUnitario(), producto.getEspacioOcupado(), producto.getPesoOcupado(), producto.getFechaExpiracion(),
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
                    producto.getPrecioUnitario(),producto.getEspacioOcupado(), producto.getPesoOcupado(), producto.getFechaExpiracion(),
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
