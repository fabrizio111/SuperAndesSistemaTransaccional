package uniandes.edu.co.proyecto.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.repositorio.BodegaRepository;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class BodegaController {

    @Autowired
    private BodegaRepository bodegaRepository;

    @GetMapping("/bodegas")
    public ResponseEntity<Collection<Bodega>> bodegas() {
        try{
            Collection<Bodega> bodegas = bodegaRepository.darBodegas();
            return ResponseEntity.ok(bodegas);
        } catch (Exception E){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/bodegas/consulta")
    public ResponseEntity<?> bodegasConsulta(@RequestParam(required = false) String listaProductos,
                                            @RequestParam(required=false) Integer idSucursal){
        try{
            //int porcentaje = bodegaRepository.mostrarPorcentajeOcupacionBodega(listaProductos, idSucursal);
            Map<String, Object> response = new HashMap<>();
            Collection<Bodega> bodegas = new ArrayList<>();
            Collection<Bodega> porcentaje = new ArrayList<>();
            System.out.println("Lista de productos: " + listaProductos);
            System.out.println("ID Sucursal: " + idSucursal);
            // Convertir listaProductos a una colección si no es null
            //Collection<String> listaProductosCollection = (lista_Productos != null && !lista_Productos.isEmpty()) 
            //? Arrays.asList(lista_Productos.split(","))
            //: new ArrayList<>();
            if((listaProductos.isEmpty()) || (idSucursal == null )){
                bodegas = bodegaRepository.darBodegas();
            } else{
                porcentaje = bodegaRepository.mostrarPorcentajeOcupacionBodega(listaProductos, idSucursal);
            }
            response.put("bodegas", bodegas);
            response.put("porcentaje", porcentaje);
            return ResponseEntity.ok(response);

        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();

        }
    }


    @PostMapping("/bodegas/new/save")
    public ResponseEntity<String> bodegaGuardar(@RequestBody Bodega bodega) {
        try {
            bodegaRepository.insertBodega(bodega.getNombre(), bodega.getTamano(), bodega.getCapacidadTotal(), bodega.getSucursalAtendida().getIdSucursal());
            return new ResponseEntity<>("Bodega creada existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear la bodega", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/bodegas/{idBodega}/edit/save")
    public ResponseEntity<String> bodegaEditarGuardar(@PathVariable("idBodega") int idBodega,
            @RequestBody Bodega bodega) {
        try {
            bodegaRepository.actualizarBodega(idBodega, bodega.getNombre(), bodega.getTamano(), bodega.getCapacidadTotal(), bodega.getSucursalAtendida().getIdSucursal());
            return new ResponseEntity<>("Bodega actualizada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar la ciudad", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/bodegas/{idBodega}/delete")
    public ResponseEntity<String> bodegaEliminar(@PathVariable("idBodega") int idBodega) {
        try {
            bodegaRepository.eliminarBodega(idBodega);
            return new ResponseEntity<>("Bodega eliminada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar la bodega", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

}
