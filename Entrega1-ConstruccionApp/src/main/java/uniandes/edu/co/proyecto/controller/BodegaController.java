package uniandes.edu.co.proyecto.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;

import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.repositorio.BodegaRepository;
import uniandes.edu.co.proyecto.repositorio.OrdenCompraRepository;
import uniandes.edu.co.proyecto.repositorio.RecepcionProductoRepository;
import uniandes.edu.co.proyecto.repositorio.SucursalRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class BodegaController {

    @Autowired
    private BodegaRepository bodegaRepository;

    @Autowired
    private SucursalRepository sucursalRepository;

    @Autowired
    private OrdenCompraRepository ordenCompraRepository;

    @Autowired
    private RecepcionProductoRepository recepcionProductoRepository;

    @GetMapping("/bodegas")
    public String bodegas(Model model) {
        try {
            Collection<Bodega> bodegas = bodegaRepository.darBodegas();
            model.addAttribute("bodegas", bodegas);
            return "bodegas";
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener las bodegas");
            return "errorListado";
        }
    }

    // @GetMapping("/bodegas/consulta")
    // public ResponseEntity<?> bodegasConsulta(@RequestParam List<String>
    // listaProductos,
    // @RequestParam Integer idSucursal) {

    // List<Object[]> resultados = (List<Object[]>)
    // bodegaRepository.mostrarPorcentajeOcupacionBodega(listaProductos,
    // idSucursal);

    // // Procesar los resultados y devolver una respuesta adecuada
    // List<Map<String, Object>> response = new ArrayList<>();
    // System.err.println("Resultados: " + resultados);
    // System.err.println("Resultados size: " + resultados.size());

    // for (Object[] fila : resultados) {
    // Map<String, Object> bodegaInfo = new HashMap<>();
    // bodegaInfo.put("idBodega", ((BigDecimal) fila[0]).longValue()); // ID de la
    // bodega
    // bodegaInfo.put("capacidadTotal", ((BigDecimal) fila[1]).longValue()); //
    // Capacidad total de la bodega
    // bodegaInfo.put("porcentajeOcupacion", ((BigDecimal) fila[2]).doubleValue());
    // // Porcentaje de ocupación
    // // calculado
    // response.add(bodegaInfo);
    // }

    // return ResponseEntity.ok(response);
    // }

    // @GetMapping("/bodegas/formulario")
    // public String bodegasConsulta(
    // @RequestParam String listaProductos, // Ahora recibimos listaProductos como
    // String
    // @RequestParam Integer idSucursal,
    // Model model) {

    // // Convertir la cadena de listaProductos en una lista de Strings
    // List<String> productos = Arrays.asList(listaProductos.split(","));

    // List<Object[]> resultados = (List<Object[]>)
    // bodegaRepository.mostrarPorcentajeOcupacionBodega(productos,
    // idSucursal);

    // // Procesar los resultados y preparar una lista para la vista
    // List<Map<String, Object>> response = new ArrayList<>();
    // for (Object[] fila : resultados) {
    // Map<String, Object> bodegaInfo = new HashMap<>();
    // bodegaInfo.put("idBodega", ((BigDecimal) fila[0]).longValue()); // ID de la
    // bodega
    // bodegaInfo.put("capacidadTotal", ((BigDecimal) fila[1]).longValue()); //
    // Capacidad total de la bodega
    // bodegaInfo.put("porcentajeOcupacion", ((BigDecimal) fila[2]).doubleValue());
    // // Porcentaje de ocupación
    // response.add(bodegaInfo);
    // }

    // // Añadir la lista de resultados al modelo
    // model.addAttribute("response", response);

    // // Retornar la vista "ConsultaOcupacionBodegas.html"
    // return "ConsultaOcupacionBodegas";
    // }

    @GetMapping("/bodegas/new")
    public String bodegaForm(Model model) {
        model.addAttribute("bodega", new Bodega());
        model.addAttribute("sucursales", sucursalRepository.darSucursales());
        return "bodegaNuevo";
    }

    @PostMapping("/bodegas/new/save")
    public String bodegaGuardar(@ModelAttribute Bodega bodega) {
        bodegaRepository.insertBodega(bodega.getNombre(), bodega.getTamano(), bodega.getCapacidadTotal(),
                bodega.getSucursalAtendida().getIdSucursal());
        return "redirect:/bodegas";
    }

    @PostMapping("/bodegas/{idBodega}/edit/save")
    public ResponseEntity<String> bodegaEditarGuardar(@PathVariable("idBodega") int idBodega,
            @RequestBody Bodega bodega) {
        try {
            bodegaRepository.actualizarBodega(idBodega, bodega.getNombre(), bodega.getTamano(),
                    bodega.getCapacidadTotal(), bodega.getSucursalAtendida().getIdSucursal());
            return new ResponseEntity<>("Bodega actualizada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar la ciudad", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/bodegas/{idBodega}/delete")
    public String bodegaEliminar(@PathVariable("idBodega") int idBodega) {
        bodegaRepository.eliminarBodega(idBodega);
        return "redirect:/bodegas";
    }

    @PostMapping("/registro-ingreso")
    public ResponseEntity<?> registrarIngreso(@RequestParam Integer ordenCompraId, @RequestParam Integer bodegaId) {
        try {

            OrdenCompra ordenCompra = ordenCompraRepository.findById(ordenCompraId)
                    .orElseThrow(() -> new RuntimeException("Orden de compra no encontrada"));

            bodegaRepository.registrarIngresoDeProductos(ordenCompra, bodegaId, recepcionProductoRepository, null,
                    null);
            ;

            return ResponseEntity.ok("Ingreso de productos registrado exitosamente.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error al registrar el ingreso de productos: " + e.getMessage());
        }

    }

    @GetMapping("/bodegas/formulario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("response", new ArrayList<>());
        model.addAttribute("isConsultaRealizada", false);
        return "ConsultaIndiceOcup";
    }

    @GetMapping("/bodegas/consulta")
    public String bodegasConsulta(
            @RequestParam String listaProductos,
            @RequestParam Integer idSucursal,
            Model model) {

        List<String> productos = Arrays.asList(listaProductos.split(","));

        List<Object[]> resultados = (List<Object[]>) bodegaRepository.mostrarPorcentajeOcupacionBodega(productos,
                idSucursal);

        List<Map<String, Object>> response = new ArrayList<>();
        for (Object[] fila : resultados) {
            Map<String, Object> bodegaInfo = new HashMap<>();
            bodegaInfo.put("idBodega", ((BigDecimal) fila[0]).longValue());
            bodegaInfo.put("capacidadTotal", ((BigDecimal) fila[1]).longValue());
            bodegaInfo.put("porcentajeOcupacion", ((BigDecimal) fila[2]).doubleValue());
            response.add(bodegaInfo);
        }

        model.addAttribute("response", response);
        model.addAttribute("isConsultaRealizada", true);

        return "ConsultaIndiceOcup";
    }

}
