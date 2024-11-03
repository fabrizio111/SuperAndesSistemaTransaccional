package uniandes.edu.co.proyecto.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

import uniandes.edu.co.proyecto.modelo.RecepcionProducto;
import uniandes.edu.co.proyecto.repositorio.RecepcionProductoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RecepcionProductoController {

    @Autowired
    private RecepcionProductoRepository recepcionProductoRepository;

    @GetMapping("/recepcionesProductos")
    public String recepcionesProductos(Model model) {
        try {
            Collection<RecepcionProducto> recepcionesProductos = recepcionProductoRepository.darRecepcionProductos();
            model.addAttribute("recepcionesProductos", recepcionesProductos);
            return "recepcionesProductos";
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener las recepciones de producto");
            return "errorListado";
        }
    }

    // @PostMapping("/recepcionesProductos/new/save")
    // public ResponseEntity<String> recepcionProductoGuardar(@RequestBody
    // RecepcionProducto recepcionProducto) {
    // try {
    // recepcionProductoRepository.insertRecepcionProducto(
    // recepcionProducto.getRecepcionProductoPK().getBodegaAsociada(),
    // recepcionProducto.getRecepcionProductoPK().getOrdenCompraAsociada(),
    // recepcionProducto.getFecha().toString());
    // return new ResponseEntity<>("Recepcion de producto creada existosamente",
    // HttpStatus.CREATED);
    // } catch (Exception e) {
    // return new ResponseEntity<>("Error al crear la recepcion de producto",
    // HttpStatus.INTERNAL_SERVER_ERROR);
    // }
    // }

    // @PostMapping("/recepcionesProductos/{idRecepcion}/edit/save")
    // public ResponseEntity<String>
    // recepcionProductoEditarGuardar(@PathVariable("idRecepcion") int idRecepcion,
    // @RequestBody RecepcionProducto recepcionProducto) {
    // try {
    // recepcionProductoRepository.actualizarRecepcionProducto(
    // idRecepcion,
    // recepcionProducto.getFecha().toString(),
    // recepcionProducto.getRecepcionProductoPK().getBodegaAsociada(),
    // recepcionProducto.getRecepcionProductoPK().getOrdenCompraAsociada());
    // return new ResponseEntity<>("Recepcion de producto actualizada
    // existosamente", HttpStatus.OK);
    // } catch (Exception e) {
    // return new ResponseEntity<>("Error al actualizar la recepcion de producto",
    // HttpStatus.INTERNAL_SERVER_ERROR);
    // }
    // }

    @GetMapping("/recepcionesProductos/{idRecepcion}/delete")
    public ResponseEntity<String> recepcionProductoEliminar(@PathVariable("idRecepcion") int idRecepcion) {
        try {
            recepcionProductoRepository.eliminarRecepcionProducto(idRecepcion);
            return new ResponseEntity<>("Recepcion de producto eliminada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar la recepcion de producto", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/recepcionesProductos/consultaSerializable")
    @Transactional(isolation = Isolation.SERIALIZABLE, rollbackFor = Exception.class)
    public String recepcionProductosConsultaS(@RequestParam(required = false) Integer idSucursal,
            @RequestParam(required = false) Integer idBodega, Model model) throws InterruptedException {
        System.out.println("idSucursal: " + idSucursal); // Agregar esta línea para depurar
        System.out.println("idBodega: " + idBodega); // Agregar esta línea para depurar
        // try{
        if (idSucursal != null && idBodega != null) {
            Thread.sleep(30000);
        }
        Collection<Object[]> resultados = recepcionProductoRepository
                .mostrarDocumentosIngresoProductosABodega(idSucursal, idBodega);
        List<Map<String, Object>> documentos = new ArrayList<>();
        for (Object[] fila : resultados) {
            Map<String, Object> documento = new HashMap<>();
            documento.put("nombreSucursal", fila[0]);
            documento.put("nombreBodega", fila[1]);
            documento.put("numeroDocumento", fila[2]);
            documento.put("fechaRecepcion", fila[3]);
            documento.put("nombreProveedor", fila[4]);
            documentos.add(documento);
        }
        model.addAttribute("documentos", documentos);
        return "consultaIngresoProductosBodegaS";
        // } catch (InterruptedException e){
        // Thread.currentThread().interrupt();
        // return "error";
        // } catch(Exception e){
        // return "error";
        // }
    }

    @GetMapping("/recepcionesProductos/consultaReadCommited")
    @Transactional(isolation = Isolation.READ_COMMITTED, rollbackFor = Exception.class)
    public String recepcionProductosConsultaR(@RequestParam(required = false) Integer idSucursal,
            @RequestParam(required = false) Integer idBodega, Model model) throws InterruptedException {

        // try{
        if (idSucursal != null && idBodega != null) {
            Thread.sleep(30000);
        }
        Collection<Object[]> resultados = recepcionProductoRepository
                .mostrarDocumentosIngresoProductosABodega(idSucursal, idBodega);
        List<Map<String, Object>> documentos = new ArrayList<>();
        for (Object[] fila : resultados) {
            Map<String, Object> documento = new HashMap<>();
            documento.put("nombreSucursal", fila[0]);
            documento.put("nombreBodega", fila[1]);
            documento.put("numeroDocumento", fila[2]);
            documento.put("fechaRecepcion", fila[3]);
            documento.put("nombreProveedor", fila[4]);
            documentos.add(documento);
        }
        model.addAttribute("documentos", documentos);
        return "consultaIngresoProductosBodegaRC";
        // } catch (InterruptedException e){
        // Thread.currentThread().interrupt();
        // return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        // } catch(Exception e){
        // return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        // }
    }

    /*
     * @GetMapping("/recepcionProductos/consulta")
     * public ResponseEntity<?> consultaRecepcionProductos(
     * 
     * @RequestParam int idSucursal,
     * 
     * @RequestParam int idBodega,
     * 
     * @RequestParam String tipoConsulta) {
     * try {
     * List<Map<String, Object>> documentos;
     * if ("SERIALIZABLE".equalsIgnoreCase(tipoConsulta)) {
     * documentos = recepcionProductosConsultaS(idSucursal, idBodega);
     * } else if ("READ_COMMITTED".equalsIgnoreCase(tipoConsulta)) {
     * documentos = recepcionProductosConsultaR(idSucursal, idBodega);
     * } else {
     * return ResponseEntity.badRequest().body("Tipo de consulta no válido");
     * }
     * return ResponseEntity.ok(documentos);
     * } catch (Exception e) {
     * return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
     * }
     * }
     * 
     * private List<Map<String, Object>> recepcionProductosConsultaS(int idSucursal,
     * int idBodega) throws InterruptedException {
     * Thread.sleep(30000); // Simulación de tiempo de espera
     * return mapResultados(recepcionProductoRepository.
     * mostrarDocumentosIngresoProductosABodega(idSucursal, idBodega));
     * }
     * 
     * private List<Map<String, Object>> recepcionProductosConsultaR(int idSucursal,
     * int idBodega) throws InterruptedException {
     * Thread.sleep(30000); // Simulación de tiempo de espera
     * return mapResultados(recepcionProductoRepository.
     * mostrarDocumentosIngresoProductosABodega(idSucursal, idBodega));
     * }
     * 
     * private List<Map<String, Object>> mapResultados(Collection<Object[]>
     * resultados) {
     * List<Map<String, Object>> documentos = new ArrayList<>();
     * for (Object[] fila : resultados) {
     * Map<String, Object> documento = new HashMap<>();
     * documento.put("nombreSucursal", fila[0]);
     * documento.put("nombreBodega", fila[1]);
     * documento.put("numeroDocumento", fila[2]);
     * documento.put("fechaRecepcion", fila[3]);
     * documento.put("nombreProveedor", fila[4]);
     * documentos.add(documento);
     * }
     * return documentos;
     * }
     */

}
