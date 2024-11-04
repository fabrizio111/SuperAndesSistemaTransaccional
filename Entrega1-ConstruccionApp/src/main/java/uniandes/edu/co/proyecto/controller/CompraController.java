package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import uniandes.edu.co.proyecto.modelo.Compra;
import uniandes.edu.co.proyecto.modelo.CompraPK;
import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.repositorio.CompraRepository;
import uniandes.edu.co.proyecto.repositorio.OrdenCompraRepository;
import uniandes.edu.co.proyecto.repositorio.ProductoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CompraController {
    @Autowired
    private CompraRepository compraRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private OrdenCompraRepository ordenCompraRepository;

    @GetMapping("/comprasProductos")
    public String compras(Model model) {
        model.addAttribute("comprasProductos", compraRepository.darComprasProductos());
        return "compras";
    }

    @GetMapping("/compras/new/{id}")
    public String comprasFrom(@PathVariable("id") int ordenId, Model model) {
        // Añade los productos al modelo
        model.addAttribute("productos", productoRepository.darProductos());

        // Carga la orden de compra correspondiente
        OrdenCompra ordenCompra = ordenCompraRepository.darOrdenCompra(ordenId);
        model.addAttribute("ordenCompra", ordenCompra);
        return "compraNuevo";
    }


    @PostMapping("/compras/new/save")
    public String comprasGuardar(@ModelAttribute("productos_id") String productos_id,
                                 @ModelAttribute("orden_compra_asociada") int orden_compra_asociada,
                                 @ModelAttribute("cantidad_Prod") float cantidad_Prod,
                                 @ModelAttribute("precio_Prod") float precio_Prod,
                                 Model model){
        Producto producto = productoRepository.darProducto(productos_id);
        OrdenCompra ordenCompra = ordenCompraRepository.darOrdenCompra(orden_compra_asociada);
        CompraPK pk = new CompraPK(producto, ordenCompra);
        Compra compra = new Compra();
        compra.setCompraPK(pk);
        compra.setCantidadProd(cantidad_Prod);
        compra.setPrecioProd(precio_Prod);
        compraRepository.insertCompra(productos_id, orden_compra_asociada, cantidad_Prod, precio_Prod);
        // Redirige al formulario con un mensaje para continuar agregando
        model.addAttribute("mensaje", "Producto agregado. ¿Quieres agregar otro?");
        return "redirect:/compras/new/" + orden_compra_asociada;  // Cambia al formulario para agregar otro producto
        //return "redirect:/compras";
    }

    @GetMapping("/compras/{productos_id}/{orden_compra_asociada}/delete")
    public String comprasEliminar(@PathVariable("productos_id") String productos_id,
                                  @PathVariable("orden_compra_asociada") int orden_compra_asociada){
        compraRepository.eliminarCompra(productos_id, orden_compra_asociada);
        return "redirect:/compras";
    }
}
