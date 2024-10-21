package uniandes.edu.co.proyecto.controller;

import java.util.Collection;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import uniandes.edu.co.proyecto.modelo.Proveedor;
import uniandes.edu.co.proyecto.repositorio.ProveedorRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class ProveedorController {
    @Autowired
    private ProveedorRepository proveedorRepository;

    @GetMapping("/proveedores")
    public String proveedores(Model model) {
        try {
            Collection<Proveedor> proveedores = proveedorRepository.darProveedores();
            model.addAttribute("proveedores", proveedores);
            return "proveedores";
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener los proveedores");
            return "errorListado";
        }
    }

    @PostMapping("/proveedores/new/save")
    public ResponseEntity<String> proveedorGuardar(@RequestBody Proveedor proveedor) {
        try {
            proveedorRepository.insertProveedor(proveedor.getNIT(), proveedor.getNombre(), proveedor.getDireccion());
            return new ResponseEntity<>("Proveedor creado existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear el proveedor", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/proveedores/{NIT}/edit/save")
    public ResponseEntity<String> proveedorEditarGuardar(@PathVariable("NIT") int NIT,
            @RequestBody Proveedor proveedor) {
        try {
            proveedorRepository.actualizarProveedor(NIT, proveedor.getNombre(), proveedor.getDireccion());
            return new ResponseEntity<>("Proveedor actualizado existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar el proveedor", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/proveedores/{NIT}/delete")
    public ResponseEntity<String> proveedorEliminar(@PathVariable("NIT") int NIT) {
        try {
            proveedorRepository.eliminarProveedor(NIT);
            return new ResponseEntity<>("Proveedor eliminado existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar el proveedor", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
