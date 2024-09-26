package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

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

@RestController
public class SuministroController {
    @Autowired
    private BodegaRepository bodegaRepository;

    @GetMapping("/bodegas")
    public Collection<Bodega> bodegas() {
        return bodegaRepository.darBodegas();
    }

    @PostMapping("/bodegas/new/save")
    public ResponseEntity<String> bodegaGuardar(@RequestBody Bodega bodega) {
        try {
            bodegaRepository.insertBodega(bodega.getNombre(), bodega.getTamano(), bodega.getSucursalAtendida());
            return new ResponseEntity<>("Bodega creada existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear la bodega", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/bodegas/{idBodega}/edit/save")
    public ResponseEntity<String> ciudadEditarGuardar(@PathVariable("idBodega") int idBodega,
            @RequestBody Bodega ciudad) {
        try {
            bodegaRepository.actualizarBodega(idBodega, ciudad.getNombre(), 0, null);
            return new ResponseEntity<>("Bodega actualizada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar la ciudad", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/ciudades/{idBodega}/delete")
    public ResponseEntity<String> ciudadEliminar(@PathVariable("idBodega") int idBodega) {
        try {
            bodegaRepository.eliminarBodega(idBodega);
            return new ResponseEntity<>("Bodega eliminada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar la bodega", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

}
