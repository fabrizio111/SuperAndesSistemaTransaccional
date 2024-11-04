package uniandes.edu.co.proyecto.controller;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;

import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.modelo.AlmacenamientoProducto;
import uniandes.edu.co.proyecto.modelo.AlmacenamientoProductoPK;
import uniandes.edu.co.proyecto.repositorio.AlmacenamientoProductoRepository;
import uniandes.edu.co.proyecto.repositorio.BodegaRepository;
import uniandes.edu.co.proyecto.repositorio.ProductoRepository;
import uniandes.edu.co.proyecto.servicios.AlmacenamientoProductoServicio;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;




@RestController
public class AlmacenamientoProductoController {
    @Autowired
    private AlmacenamientoProductoRepository almacenamientoProductoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private BodegaRepository bodegaRepository;

    @Autowired
    private AlmacenamientoProductoServicio almacenamientoProductoServicio;

    @GetMapping("/almacenamientosProductos/new")
    public String almacenamientoProductoForm(Model model) {
        model.addAttribute("bodegas", bodegaRepository.darBodegas());
        model.addAttribute("productos", productoRepository.darProductos());
        return "almacenamientoProductoNuevo";
    }

    @PostMapping("/almacenamientosProductos/new")
    public String almacenamientoProductoGuardar(@ModelAttribute("bodega_asociada") int bodegaAsociada,
            @ModelAttribute("producto_asociado") String productoAsociado, @ModelAttribute("costo_prom_prod") float costoPromedioProd,
            @ModelAttribute("capacidad_bod_prod") int capacidadBodegaProd, @ModelAttribute("punto_re_orden") int puntoReOrden) {
        Bodega bodega = bodegaRepository.darBodega(bodegaAsociada);
        Producto producto = productoRepository.darProducto(productoAsociado);
        AlmacenamientoProductoPK pk = new AlmacenamientoProductoPK(bodega, producto);
        AlmacenamientoProducto almacenamientoProducto = new AlmacenamientoProducto();
        almacenamientoProducto.setPk(pk);
        almacenamientoProducto.setCostoPromedioProducto(costoPromedioProd);
        almacenamientoProducto.setcapacidadBodProd(capacidadBodegaProd);
        almacenamientoProducto.setPuntoReorden(puntoReOrden);
        almacenamientoProductoServicio.insertAlmacenamientoProducto(bodegaAsociada, productoAsociado, costoPromedioProd, capacidadBodegaProd, puntoReOrden);
        almacenamientoProductoRepository.insertAlmacenamientoProducto(almacenamientoProducto.getPk().getBodegaAsociada().getIdBodega(), almacenamientoProducto.getPk().getProductoAsociado().getCodigoBarras(), almacenamientoProducto.getCostoPromedioProducto(), almacenamientoProducto.getcapacidadBodProd(), almacenamientoProducto.getPuntoReorden());
        return "redirect:/almacenamientosProductos";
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

    @GetMapping("/almacenamientosProductos/{idBodega}/{idProducto}/delete")
    public String almacenamientoProductoEliminar(@PathVariable("idBodega") int idBodega,
            @PathVariable("idProducto") String idProducto) {
        almacenamientoProductoRepository.eliminarAlmacenamientoProducto(idBodega, idProducto);
        return "redirect:/almacenamientosProductos";
    }
}
