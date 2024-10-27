package uniandes.edu.co.proyecto.controller;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import uniandes.edu.co.proyecto.modelo.Ciudad;
import uniandes.edu.co.proyecto.modelo.Enumeraciones;
import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.repositorio.OrdenCompraRepository;
import uniandes.edu.co.proyecto.repositorio.ProveedorRepository;
import uniandes.edu.co.proyecto.repositorio.SucursalRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class OrdenCompraController {

    @Autowired
    private OrdenCompraRepository ordenCompraRepository;

    @Autowired
    private SucursalRepository sucursalRepository;

    @Autowired
    private ProveedorRepository proveedorRepository;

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

    @GetMapping("/ordenesCompras/new")
    public String nuevaOrdenCompraForm(Model model) {
        OrdenCompra ordenCompra = new OrdenCompra();
        ordenCompra.setFecha_creacion(LocalDate.now().toString()); // Establecer la fecha de creación como la fecha actual
        ordenCompra.setEstado(Enumeraciones.EstadosOrden.VIGENTE); // Establecer el estado por defecto como VIGENTE
        model.addAttribute("ordenCompra", ordenCompra);
        model.addAttribute("sucursales", sucursalRepository.darSucursales());
        model.addAttribute("proveedores", proveedorRepository.darProveedores());
        return "ordenCompraNuevo";
    }

    @PostMapping("/ordenesCompras/new/save")
    public String guardarNuevaOrdenCompra(@ModelAttribute OrdenCompra ordenCompra) {
        ordenCompraRepository.insertOrdenCompra(ordenCompra.getFecha_creacion(), ordenCompra.getFecha_entrega(),
                ordenCompra.getEstado().toString(), ordenCompra.getSucursal_asociada().getIdSucursal(),
                ordenCompra.getProveedor_asociado().getNIT());
        return "redirect:/ordenesCompras";
    }

    @GetMapping("/ordenesCompras/{id}/edit")
    public String ordenCompraEditarForm(@PathVariable("id") int id, Model model) {
        OrdenCompra ordenCompra = ordenCompraRepository.darOrdenCompra(id);

        if (ordenCompra != null) {
            ordenCompra.setFecha_creacion(ordenCompra.getFecha_creacion());
            model.addAttribute("ordenCompra", ordenCompra);
            model.addAttribute("sucursales", sucursalRepository.darSucursales());
            model.addAttribute("proveedores", proveedorRepository.darProveedores());
            return "ordenCompraEditar";
        } else {
            return "redirect:/ordenesCompras";
        }
    }

    @PostMapping("/ordenesCompras/{id}/edit/save")
    public String guardarOrdenCompraEditada(@PathVariable("id") int id, @ModelAttribute OrdenCompra ordenCompra) {
        ordenCompraRepository.actualizarOrdenCompra(id, ordenCompra.getFecha_creacion(), ordenCompra.getFecha_entrega(),
                ordenCompra.getEstado().toString(), ordenCompra.getSucursal_asociada().getIdSucursal(),
                ordenCompra.getProveedor_asociado().getNIT());
        return "redirect:/ordenesCompras";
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
    public String eliminarOrdenCompra(@PathVariable("id_orden_compra") int id_orden_compra) {
        ordenCompraRepository.deleteById(id_orden_compra);
        return "redirect:/ordenesCompras";
    }

}
