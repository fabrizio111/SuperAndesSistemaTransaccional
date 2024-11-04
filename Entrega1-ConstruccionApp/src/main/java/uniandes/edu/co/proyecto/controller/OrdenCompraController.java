package uniandes.edu.co.proyecto.controller;

import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.ui.Model;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.AlmacenamientoProducto;
import uniandes.edu.co.proyecto.modelo.AlmacenamientoProductoPK;
import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.*;
import uniandes.edu.co.proyecto.modelo.Compra;
import uniandes.edu.co.proyecto.modelo.Enumeraciones;
import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.modelo.RecepcionProducto;
import uniandes.edu.co.proyecto.modelo.Sucursal;
import uniandes.edu.co.proyecto.repositorio.OrdenCompraRepository;
import uniandes.edu.co.proyecto.repositorio.ProductoRepository;
import uniandes.edu.co.proyecto.repositorio.ProveedorRepository;
import uniandes.edu.co.proyecto.repositorio.SucursalRepository;
import uniandes.edu.co.proyecto.servicios.RecepcionesServicio;
import uniandes.edu.co.proyecto.repositorio.RecepcionProductoRepository;
import uniandes.edu.co.proyecto.repositorio.AlmacenamientoProductoRepository;
import uniandes.edu.co.proyecto.repositorio.BodegaRepository;
import uniandes.edu.co.proyecto.repositorio.CompraRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

//import jakarta.transaction.Transactional;

@Controller
public class OrdenCompraController {

    @Autowired
    private OrdenCompraRepository ordenCompraRepository;

    @Autowired
    private SucursalRepository sucursalRepository;

    @Autowired
    private ProveedorRepository proveedorRepository;

    @Autowired
    private RecepcionProductoRepository recepcionProductoRepository;

    @Autowired
    private AlmacenamientoProductoRepository almacenamientoProductoRepository;

    @Autowired
    private BodegaRepository bodegaRepository;

    @Autowired
    private CompraRepository compraRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private RecepcionesServicio recepcionesServicio;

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
        ordenCompra.setFecha_creacion(LocalDate.now()); // Establecer la fecha de creación como la fecha actual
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
        OrdenCompra ordenGuardada = ordenCompraRepository.findLastInsertedOrder();
        String idOrdenCompraStr = String.valueOf(ordenGuardada.getId_orden_compra());
        System.out.println("Orden de compra guardada con id: " + idOrdenCompraStr);
        return "redirect:/compras/new/" + idOrdenCompraStr;
    }

    @GetMapping("/ordenesCompras/{id}/edit")
    public String ordenCompraEditarForm(@PathVariable("id") int id, Model model) {
        OrdenCompra ordenCompra = ordenCompraRepository.darOrdenCompra(id);

        if (ordenCompra != null) {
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

    @GetMapping("/ordenesCompras/{id_orden_compra}/cambioEstado")
    public String anularOrdenCompra(@PathVariable("id_orden_compra") int id_orden_compra) {
        ordenCompraRepository.anularOrdenCompra(id_orden_compra);
        return "redirect:/ordenesCompras";
    }

    @GetMapping("/ordenesCompras/{id_orden_compra}/delete")
    public String eliminarOrdenCompra(@PathVariable("id_orden_compra") int id_orden_compra) {
        ordenCompraRepository.deleteById(id_orden_compra);
        return "redirect:/ordenesCompras";
    }

    @GetMapping("/ordenesCompras/recepcion")
    public String recibirOrdenCompra(Model model) {
        return "consultaRecibirIngresoProductos";
    }

    @GetMapping("/ordenesCompras/recibir")
    public String recibirOrdenCompraenBodega(
            @RequestParam(value = "id_orden_compra", required = true) int id_orden_compra) {
        System.out.println("Recibiendo orden de compra" + id_orden_compra);
        
        return recepcionesServicio.recibirOrdenCompraenBodega(id_orden_compra);

    }

}
