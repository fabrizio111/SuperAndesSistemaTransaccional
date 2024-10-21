package uniandes.edu.co.proyecto.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.repositorio.ProductoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping("/productos")
    public String productos(Model model) {
        try {
            Collection<Producto> productos = productoRepository.darProductos();
            model.addAttribute("productos", productos);
            return "productos";
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener los productos");
            return "errorListado";
        }
    }

    public ResponseEntity<Collection<Producto>> productos() {
        try {
            Collection<Producto> productos = productoRepository.darProductos();
            return ResponseEntity.ok(productos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/productos/{codigoBarras}")
    public ResponseEntity<Producto> producto(@PathVariable("codigoBarras") String codigoBarras) {
        try {
            Producto producto = productoRepository.darProducto(codigoBarras);
            return ResponseEntity.ok(producto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/productos/consulta/{nombre}")
    public ResponseEntity<Producto> productoNombre(@PathVariable("nombre") String nombre) {
        try {
            Producto producto = productoRepository.darProductoNombre(nombre);
            return ResponseEntity.ok(producto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/productos/consulta")
    public ResponseEntity<?> productosConsulta(@RequestParam(required=false) Float precio_min,
                                            @RequestParam(required=false) Float precio_max,
                                            @RequestParam(required=false) String fecha_expiracion_min,
                                            @RequestParam(required=false) String nombreCategoria,
                                            @RequestParam(required=false) String nombreSucursal,
                                            @RequestParam(required=false) String nombreBodega){
        try{
            Map<String, Object> response = new HashMap<>();
            Collection<Producto> productos = new ArrayList<>();
            Collection<Producto> productosCaracteristicas = new ArrayList<>();
            Collection<Producto> productosOrdenCompra = new ArrayList<>();
            Collection<Producto> productosInventarioBodega = new ArrayList<>();
            System.out.println("precio_min" + precio_min);
            System.out.println("precio_max" + precio_max);
            System.out.println("fecha_expiracion" + fecha_expiracion_min);
            System.out.println("categoria" + nombreCategoria);
            System.out.println("nombresucursal" + nombreSucursal);
            System.out.println("nombrebodega" + nombreBodega);
            productosOrdenCompra = productoRepository.mostrarProductosOrdenCompra();
            if(precio_min != null || precio_max != null || fecha_expiracion_min != null ) {
                productosCaracteristicas = productoRepository.mostrarProductosCaracteristicas(precio_min, precio_max,fecha_expiracion_min,nombreSucursal, nombreCategoria);
            } else if (nombreBodega != null || nombreSucursal != null){
                productosInventarioBodega = productoRepository.mostrarInventarioBodega(nombreSucursal, nombreBodega);
            } else {
                productosOrdenCompra = productoRepository.mostrarProductosOrdenCompra();
                productos = productoRepository.darProductos();
            }
            response.put("productos", productos);
            response.put("productosCaracteristicas", productosCaracteristicas);
            response.put("productosOrdenCompra", productosOrdenCompra);
            response.put("inventarioBodega", productosInventarioBodega);
            return ResponseEntity.ok(response);

        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();

        }
    }

    @PostMapping("/productos/new/save")
    public ResponseEntity<String> productoGuardar(@RequestBody Producto producto) {
        try {
            productoRepository.insertProducto(producto.getCodigoBarras(),
                    producto.getNombre(), producto.getCostoBodega(),
                    producto.getPrecioUnitario(), producto.getEspacioOcupado(),
                    producto.getPesoOcupado(), producto.getFechaExpiracion(),
                    producto.getCategoria().getCodigo());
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
                    producto.getCategoria().getCodigo());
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
