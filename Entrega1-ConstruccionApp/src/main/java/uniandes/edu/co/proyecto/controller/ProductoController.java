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
import uniandes.edu.co.proyecto.repositorio.BodegaRepository;
import uniandes.edu.co.proyecto.repositorio.CategoriaRepository;
import uniandes.edu.co.proyecto.repositorio.ProductoRepository;
import uniandes.edu.co.proyecto.repositorio.SucursalRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private SucursalRepository sucursalRepository;

    @Autowired
    private BodegaRepository bodegaRepository;

    @GetMapping("/productos")
    public String productos(Model model,
                            String precioMinStr,
                            String precioMaxStr,
                            String fechaExpiracionMin,
                            String nombreSucursal,
                            String nombreCategoria) {
        model.addAttribute("categorias", categoriaRepository.darCategorias());
        model.addAttribute("sucursales", sucursalRepository.darSucursales());
        if ((precioMinStr == null || precioMinStr.equals(""))|| (precioMaxStr == null || precioMaxStr.equals("")) || (fechaExpiracionMin == null || fechaExpiracionMin.equals("")) || (nombreCategoria == null || nombreCategoria.equals("")) || (nombreSucursal == null || nombreSucursal.equals(""))) {
            Collection<Producto> productos = productoRepository.darProductos();
            model.addAttribute("productos", productos);
            return "productos";
        } else {
            Float precioMin = Float.parseFloat(precioMinStr);
            Float precioMax = Float.parseFloat(precioMaxStr);
            System.out.println("Precio Min: " + precioMin+precioMin.getClass());
            System.out.println("Precio Max: " + precioMax+ precioMax.getClass());
            System.out.println("Fecha Expiración: " + fechaExpiracionMin+fechaExpiracionMin.getClass());
            System.out.println("Nombre Categoría: " + nombreCategoria+nombreCategoria.getClass());
            System.out.println("Nombre Sucursal: " + nombreSucursal+nombreSucursal.getClass());
            model.addAttribute("productos",productoRepository.mostrarProductosCaracteristicas(precioMin, precioMax, fechaExpiracionMin, nombreSucursal, nombreCategoria));
            //model.addAttribute("productos",productoRepository.mostrarProductosCaracteristicas(precioMin, precioMax,fechaExpiracionMin,nombreSucursal));
            return "productos";
        }
    }

    @GetMapping("/productos/new")
    public String productoForm(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaRepository.darCategorias());
        return "productoNuevo";
    }

    @PostMapping("/productos/new/save")
    public String productoGuardar(@ModelAttribute Producto producto) {
        productoRepository.insertProducto(producto.getCodigoBarras(), producto.getNombre(), producto.getCostoBodega(),
                producto.getPrecioUnitario(),
                producto.getEspacioOcupado(), producto.getPesoOcupado(), producto.getFechaExpiracion(),
                producto.getCategoria().getCodigo());
        return "redirect:/productos";
    }

    @GetMapping("/productos/{codigoBarras}/edit")
    public String productoEditarForm(@PathVariable("codigoBarras") String codigoBarras, Model model) {
        Producto producto = productoRepository.darProducto(codigoBarras);
        if (producto != null) {
            model.addAttribute("producto", producto);
            model.addAttribute("categorias", categoriaRepository.darCategorias());
            return "productoEditar";
        } else {
            return "redirect:/productos";
        }
    }

    @PostMapping("/productos/{codigoBarras}/edit/save")
    public String productoEditarGuardar(@PathVariable("codigoBarras") String codigoBarras,
            @ModelAttribute Producto producto) {
        productoRepository.actualizarProducto(codigoBarras, producto.getNombre(), producto.getCostoBodega(),
                producto.getPrecioUnitario(), producto.getEspacioOcupado(), producto.getPesoOcupado(),
                producto.getFechaExpiracion(),
                producto.getCategoria().getCodigo());
        return "redirect:/productos";
    }

    @GetMapping("/productos/{codigoBarras}/delete")
    public String productoEliminar(@PathVariable("codigoBarras") String codigoBarras) {
        productoRepository.eliminarProducto(codigoBarras);
        return "redirect:/productos";
    }

    @GetMapping("/productos/buscar")
    public String buscarProducto(@RequestParam(value = "codigo", required = false) String codigo,
            @RequestParam(value = "nombre", required = false) String nombre,
            Model model) {
        Collection<Producto> productos = null;
        if (codigo != null && !codigo.isEmpty()) {
            productos = productoRepository.buscarPorCodigoBarras(codigo);
        } else if (nombre != null && !nombre.isEmpty()) {
            productos = productoRepository.buscarPorNombre(nombre);
        }
        model.addAttribute("productos", productos);
        return "productoDetalle";
    }

    @GetMapping("/productos/consulta")
    public ResponseEntity<?> productosConsulta(@RequestParam(required = false) Float precio_min,
            @RequestParam(required = false) Float precio_max,
            @RequestParam(required = false) String fecha_expiracion_min,
            @RequestParam(required = false) String nombreCategoria,
            @RequestParam(required = false) String nombreSucursal,
            @RequestParam(required = false) String nombreBodega) {
        try {
            Map<String, Object> response = new HashMap<>();
            Collection<Producto> productos = new ArrayList<>();
            Collection<Producto> productosCaracteristicas = new ArrayList<>();
            Collection<Producto> productosOrdenCompra = new ArrayList<>();
            Collection<Producto> productosInventarioBodega = new ArrayList<>();
            // System.out.println("precio_min" + precio_min);
            // System.out.println("precio_max" + precio_max);
            // System.out.println("fecha_expiracion" + fecha_expiracion_min);
            // System.out.println("categoria" + nombreCategoria);
            // System.out.println("nombresucursal" + nombreSucursal);
            // System.out.println("nombrebodega" + nombreBodega);
            System.out.println("Bodega: " + nombreBodega + ", Sucursal: " + nombreSucursal);

            productosOrdenCompra = productoRepository.mostrarProductosOrdenCompra();
            if (precio_min != null || precio_max != null || fecha_expiracion_min != null) {
                productosCaracteristicas = productoRepository.mostrarProductosCaracteristicas(precio_min,precio_max, fecha_expiracion_min, nombreSucursal, nombreCategoria);
            } else if (nombreBodega != null || nombreSucursal != null) {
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

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();

        }
    }

    @GetMapping("/productos/formulario")
    public String productosConsulta(
            @RequestParam(required = false) Float precio_min,
            @RequestParam(required = false) Float precio_max,
            @RequestParam(required = false) String fecha_expiracion_min,
            @RequestParam(required = false) String nombreCategoria,
            @RequestParam(required = false) String nombreSucursal,
            @RequestParam(required = false) String nombreBodega,
            Model model) {

        System.out.println("Bodega: " + nombreBodega + ", Sucursal: " + nombreSucursal);

        Collection<Producto> productosInventarioBodega = new ArrayList<>();

        if (nombreBodega != null || nombreSucursal != null) {
            productosInventarioBodega = productoRepository.mostrarInventarioBodega(nombreSucursal, nombreBodega);
        }

        model.addAttribute("productosInventarioBodega", productosInventarioBodega);
        model.addAttribute("sucursales", sucursalRepository.darSucursales());
        model.addAttribute("bodegas", bodegaRepository.darBodegas());

        return "ConsultaInvBodegas";
    }

    @GetMapping("/productos/orden-compra")
    public String consultaProductosOrdenCompra(Model model) {
    // Llama a la consulta que muestra productos que necesitan orden de compra
        Collection<Producto> productosOrdenCompra = new ArrayList<>();
        productosOrdenCompra = productoRepository.mostrarProductosOrdenCompra();
        System.out.println("Productosordencompra: "+ productosOrdenCompra);
    // Añadir los resultados al modelo para la vista
        model.addAttribute("productosOrdenCompra", productosOrdenCompra);

        return "consultaOrdenCompra";  
}


}
