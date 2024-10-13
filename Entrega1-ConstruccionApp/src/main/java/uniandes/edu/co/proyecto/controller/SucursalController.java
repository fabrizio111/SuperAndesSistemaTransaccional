package uniandes.edu.co.proyecto.controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;


import uniandes.edu.co.proyecto.modelo.Sucursal;
import uniandes.edu.co.proyecto.repositorio.SucursalRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SucursalController {
    @Autowired
    private SucursalRepository sucursalRepository;

    @GetMapping("/sucursales")
    public String sucursales(Model model) {
        try {
            Collection<Sucursal> sucursales = sucursalRepository.darSucursales();
            model.addAttribute("sucursales", sucursales);
            return "sucursales";
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener las sucursales");
            return "errorListado";
        }
    }

    @GetMapping("/sucursales/consulta")
    public ResponseEntity<?> sucursalesconsulta(@RequestParam(required=false) String codigoBarras,
                                                @RequestParam(required=false) String nombreProducto){
        try{
            Map<String, Object> response = new HashMap<>();
            Collection<Sucursal> sucursales= new ArrayList<>();
            Collection<Sucursal> sucursalesDisponibilidad = new ArrayList<>();
            System.out.println("codigoBarras" + codigoBarras);
            System.out.println("nombreProducto" + nombreProducto);
            if((codigoBarras == null || codigoBarras.isEmpty()) && (nombreProducto == null || nombreProducto.isEmpty())){
                sucursales = sucursalRepository.darSucursales();
            } else {
                sucursalesDisponibilidad = sucursalRepository.mostrarSucursalesDisponibilidadProducto(codigoBarras, nombreProducto);
            }
            response.put("sucursales", sucursales);
            response.put("mostrarSucursalesDisponibilidadProducto", sucursalesDisponibilidad);
            return ResponseEntity.ok(response);
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/sucursales/new/save")
    public ResponseEntity<?> sucursalGuardar(@RequestBody Sucursal sucursal) {
        try {
            sucursalRepository.insertSucursal(sucursal.getNombre(), sucursal.getTamano(), sucursal.getDireccion(),
                    sucursal.getTelefono(), sucursal.getCiudadUbicada().getCodigo_Ciudad());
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
                    sucursal.getTamano(), sucursal.getTelefono(), sucursal.getCiudadUbicada().getCodigo_Ciudad());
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
