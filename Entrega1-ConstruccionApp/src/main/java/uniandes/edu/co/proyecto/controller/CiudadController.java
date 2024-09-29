package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.Ciudad;
import uniandes.edu.co.proyecto.repositorio.CiudadRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class CiudadController {
    @Autowired
    private CiudadRepository ciudadRepository;

    @GetMapping("/ciudades")
    public ResponseEntity<Collection<Ciudad>> ciudades(){
        try {
            Collection<Ciudad> ciudades = ciudadRepository.darCiudades();
            return ResponseEntity.ok(ciudades);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping ("/ciudades/new/save")
    public ResponseEntity<String> ciudadGuardar(@RequestBody Ciudad ciudad){
        try{
            ciudadRepository.insertCiudad(ciudad.getNombre());
            return new ResponseEntity<>("Ciudad creada existosamente", HttpStatus.CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>("Error al crear la ciudad", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping ("/ciudades/{codigo_Ciudad}/edit/save")
    public ResponseEntity<String> ciudadEditarGuardar(@PathVariable ("codigo_Ciudad") int codigo_Ciudad, @RequestBody Ciudad ciudad){
        try{
            ciudadRepository.actualizarCiudad(codigo_Ciudad, ciudad.getNombre());
            return new ResponseEntity<>("Ciudad actualizada existosamente", HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>("Error al actualizar la ciudad", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/ciudades/{codigo_Ciudad}/delete")
    public ResponseEntity<String> ciudadEliminar(@PathVariable ("codigo_Ciudad") int codigo_Ciudad){
        try{
            ciudadRepository.eliminarCiudad(codigo_Ciudad);
            return new ResponseEntity<>("Ciudad eliminada existosamente", HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>("Error al eliminar la ciudad", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
}
