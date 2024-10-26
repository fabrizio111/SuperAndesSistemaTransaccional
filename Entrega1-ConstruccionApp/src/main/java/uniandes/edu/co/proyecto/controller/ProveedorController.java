package uniandes.edu.co.proyecto.controller;

import java.util.Collection;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;


import uniandes.edu.co.proyecto.modelo.Proveedor;
import uniandes.edu.co.proyecto.repositorio.ProveedorRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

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

    @GetMapping("/proveedores/new")
    public String proveedorForm(Model model) {
        model.addAttribute("proveedor", new Proveedor());
        return "proveedorNuevo";
    }

    @PostMapping("/proveedores/new/save")
    public String proveedorGuardar(@ModelAttribute Proveedor proveedor) {
        proveedorRepository.insertProveedor(proveedor.getNIT(), proveedor.getNombre(), proveedor.getDireccion());
        return "redirect:/proveedores";
    }


    @GetMapping("/proveedores/{NIT}/edit")
    public String proveedorEditar(@PathVariable("NIT") int NIT, Model model) {
        Proveedor proveedor = proveedorRepository.darProveedor(NIT);
        if (proveedor != null) {
            model.addAttribute("proveedor", proveedor);
            return "proveedorEditar";
        } else {
            return "redirect:/proveedores";
        }
    }

    @PostMapping("/proveedores/{NIT}/edit/save")
    public String proveedorEditarGuardar(@PathVariable("NIT") int NIT, @ModelAttribute Proveedor proveedor) {
        proveedorRepository.actualizarProveedor(NIT, proveedor.getNombre(), proveedor.getDireccion());
        return "redirect:/proveedores";

    }

    @GetMapping("/proveedores/{NIT}/delete")
    public String proveedorEliminar(@PathVariable("NIT") int NIT) {
        proveedorRepository.eliminarProveedor(NIT);
        return "redirect:/proveedores";
    }
}
