package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.Empaque;
import uniandes.edu.co.proyecto.repositorio.EmpaqueRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class EmpaqueController {
    @Autowired
    private EmpaqueRepository empaqueRepository;

    @GetMapping("/empaques")
    public ResponseEntity<Collection<Empaque>> empaques() {
        try {
            Collection<Empaque> empaques = empaqueRepository.darEmpaques();
            return ResponseEntity.ok(empaques);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/empaques/new/save")
    public ResponseEntity<String> empaqueGuardar(@RequestBody Empaque empaque) {
        try {
            empaqueRepository.insertEmpaque(empaque.getPresentacion(), empaque.getCantidadPresentacion(),
                    empaque.getUnidadMedida());
            return new ResponseEntity<>("Empaque creado existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear el empaque", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/empaques/{prod_codigo_barras}/edit/save")
    public ResponseEntity<String> empaqueEditarGuardar(@PathVariable("prod_codigo_barras") int prod_codigo_barras,
            @RequestBody Empaque empaque) {
        try {
            empaqueRepository.actualizarEmpaque(prod_codigo_barras, empaque.getPresentacion(),
                    empaque.getCantidadPresentacion(), empaque.getUnidadMedida());
            return new ResponseEntity<>("Empaque actualizado existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar el empaque", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/empaques/{prod_codigo_barras}/delete")
    public ResponseEntity<String> empaqueEliminar(@PathVariable("prod_codigo_barras") int prod_codigo_barras) {
        try {
            empaqueRepository.eliminarEmpaque(prod_codigo_barras);
            return new ResponseEntity<>("Empaque eliminado existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar el empaque", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

}
