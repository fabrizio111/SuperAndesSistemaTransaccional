package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.Sucursal;
import uniandes.edu.co.proyecto.repositorio.SucursalRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class SucursalController {
    @Autowired
    private SucursalRepository sucursalRepository;

    @GetMapping("/sucursales")
    public Collection<Sucursal> sucursales() {
        return sucursalRepository.darSucursales();
    }

    @PostMapping("/sucursales/new/save")
    public ResponseEntity<String> sucursalGuardar(@RequestBody Sucursal sucursal) {
        try {
            sucursalRepository.insertSucursal(sucursal.getNombre(), sucursal.getTamano(), sucursal.getDireccion(),
                    sucursal.getTelefono(), sucursal.getCiudadUbicada());
            return new ResponseEntity<>("Sucursal creada existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear la sucursal", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/sucursales/{idSucursal}/edit/save")
    public ResponseEntity<String> sucursalEditarGuardar(@PathVariable("idSucursal") int idSucursal,
            @RequestBody Sucursal sucursal) {
        try {
            sucursalRepository.actualizarSucursal(idSucursal, sucursal.getNombre(), sucursal.getDireccion(),
                    sucursal.getTamano(), sucursal.getTelefono(), sucursal.getCiudadUbicada());
            return new ResponseEntity<>("Sucursal actualizada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar la sucursal", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/sucursales/{idSucursal}/delete")
    public ResponseEntity<String> sucursalEliminar(@PathVariable("idSucursal") int idSucursal) {
        try {
            sucursalRepository.eliminarSucursal(idSucursal);
            return new ResponseEntity<>("Sucursal eliminada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar la sucursal", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
