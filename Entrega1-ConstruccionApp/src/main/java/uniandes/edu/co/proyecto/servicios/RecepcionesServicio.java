package uniandes.edu.co.proyecto.servicios;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import uniandes.edu.co.proyecto.modelo.AlmacenamientoProducto;
import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.Compra;
import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.modelo.RecepcionProducto;
import uniandes.edu.co.proyecto.modelo.Sucursal;
import uniandes.edu.co.proyecto.repositorio.*;

@Service
public class RecepcionesServicio {

    private OrdenCompraRepository ordenCompraRepository;
    private CompraRepository compraRepository;
    private ProductoRepository productoRepository;
    private SucursalRepository sucursalRepository;
    private BodegaRepository bodegaRepository;
    private AlmacenamientoProductoRepository almacenamientoProductoRepository;
    private RecepcionProductoRepository recepcionProductoRepository;

    public RecepcionesServicio(OrdenCompraRepository ordenCompraRepository, CompraRepository compraRepository, ProductoRepository productoRepository, SucursalRepository sucursalRepository,
            BodegaRepository bodegaRepository, AlmacenamientoProductoRepository almacenamientoProductoRepository, RecepcionProductoRepository recepcionProductoRepository){
                this.ordenCompraRepository = ordenCompraRepository;
                this.compraRepository= compraRepository;
                this.productoRepository = productoRepository;
                this.sucursalRepository = sucursalRepository;
                this.bodegaRepository = bodegaRepository;
                this.almacenamientoProductoRepository=almacenamientoProductoRepository;
                this.recepcionProductoRepository=recepcionProductoRepository;
            }

    
    @Transactional(isolation = Isolation.SERIALIZABLE, rollbackFor = Exception.class)
    public String recibirOrdenCompraenBodega(
            @RequestParam(value = "id_orden_compra", required = true) int id_orden_compra) {
        
        OrdenCompra ordenCompra = ordenCompraRepository.darOrdenCompra(id_orden_compra); // bien
        ordenCompraRepository.actualizarEstadoOrdenCompra(id_orden_compra); // bien
        // List<Compra> compras = ordenCompra.getCompras(); // bien
        // Get compras by orden compra
        List<Compra> compras = compraRepository.darCompraPorOrdenCompra(id_orden_compra);

        List<Producto> productos = new ArrayList<Producto>();
        for (Compra compra : compras) {
            Producto produto = productoRepository.darProducto(compra.getProducto_fk());
            productos.add(produto);
        }
        Sucursal sucursal = sucursalRepository.darSucursal(ordenCompra.getSucursal_id());
        List<Bodega> bodegas = bodegaRepository.darBodegasporSucursal(sucursal.getIdSucursal());
        Bodega bodega = bodegas.get(0);

        for (Producto producto : productos) {
            AlmacenamientoProducto puntoreOrden = almacenamientoProductoRepository
                    .darAlmacenamientoProducto(bodega.getIdBodega(), producto.getCodigoBarras());

            if (almacenamientoProductoRepository.darAlmacenamientoProducto(bodega.getIdBodega(),
                    producto.getCodigoBarras()) != null) {
                almacenamientoProductoRepository.actualizarAlmacenamientoProducto(bodega.getIdBodega(),
                        producto.getCodigoBarras(), puntoreOrden.getCostoPromedioProducto(),
                        puntoreOrden.getcapacidadBodProd() + 1, puntoreOrden.getPuntoReorden());
            } else
                almacenamientoProductoRepository.insertAlmacenamientoProducto(bodega.getIdBodega(),
                        producto.getCodigoBarras(), puntoreOrden.getCostoPromedioProducto(),
                        puntoreOrden.getcapacidadBodProd() + 1, puntoreOrden.getPuntoReorden())

                ;

            RecepcionProducto recepcionProducto = (RecepcionProducto) recepcionProductoRepository
                    .darRecepcionProducto(bodega.getIdBodega(), ordenCompra.getId_orden_compra());

            recepcionProductoRepository.actualizarRecepcionProducto(bodega.getIdBodega(),
                    ordenCompra.getId_orden_compra(), recepcionProducto.getFecha());

            // AlmacenamientoProductoPK almacenamientoProductoPK = new
            // AlmacenamientoProductoPK(bodega, producto);
            // AlmacenamientoProducto almacenamientoProducto = new AlmacenamientoProducto();
            // almacenamientoProducto.setPk(almacenamientoProductoPK);

            // almacenamientoProductoRepository.insertAlmacenamientoProducto(
            // almacenamientoProducto.getPk().getBodegaAsociada().getIdBodega(),
            // almacenamientoProducto.getPk().getProductoAsociado().getCodigoBarras(),
            // (float) 0.0,
            // bodega.getCapacidadTotal(),
            // puntoreOrden.getPuntoReorden());
        }

        return "redirect:/ordenesCompras";
        // return "redirect:/ordenesCompras";

    }

    @Transactional(isolation = Isolation.SERIALIZABLE, readOnly=true, rollbackFor = Exception.class)
public List<Map<String, Object>> recepcionProductosConsultaS(Integer idSucursal, Integer idBodega) throws InterruptedException {
    System.out.println("idSucursal: " + idSucursal); // Debugging
    System.out.println("idBodega: " + idBodega); // Debugging
    
    Collection<Object[]> resultados = recepcionProductoRepository
            .mostrarDocumentosIngresoProductosABodega(idSucursal, idBodega);

    if (idSucursal != null && idBodega != null) {
        Thread.sleep(30000); // Simulating a delay for concurrency testing
    }
    
    resultados = recepcionProductoRepository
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
    return documentos;
}


    @Transactional(isolation = Isolation.READ_COMMITTED, readOnly=true, rollbackFor = Exception.class)
    public List<Map<String, Object>> recepcionProductosConsultaRC(Integer idSucursal,
            Integer idBodega) throws InterruptedException {

                Collection<Object[]> resultados = recepcionProductoRepository
                .mostrarDocumentosIngresoProductosABodega(idSucursal, idBodega);
    
        if (idSucursal != null && idBodega != null) {
            Thread.sleep(30000); // Simulating a delay for concurrency testing
        }
        
        resultados = recepcionProductoRepository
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
        return documentos;
    }
    
}
