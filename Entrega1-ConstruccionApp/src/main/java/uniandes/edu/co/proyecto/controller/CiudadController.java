package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import uniandes.edu.co.proyecto.modelo.Ciudad;
import uniandes.edu.co.proyecto.repositorio.CiudadRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class CiudadController {
    @Autowired
    private CiudadRepository ciudadRepository;

    @GetMapping("/ciudades")
    public String ciudades(Model model){
        try{
            Collection<Ciudad> ciudades = ciudadRepository.darCiudades();
            model.addAttribute("ciudades", ciudades);
            return "ciudades";
        }
        catch (Exception e){
            model.addAttribute("error", "Error al obtener las ciudades");
            return "errorListado";
        }
    }

    @GetMapping("/ciudades/new")
    public String ciudadForm(Model model) {
        model.addAttribute("ciudad", new Ciudad());
        return "ciudadNuevo";
    }

    @PostMapping("/ciudades/new/save")
    public String ciudadGuardar(@ModelAttribute Ciudad ciudad) {
        ciudadRepository.insertCiudad(ciudad.getNombre());
        return "redirect:/ciudades";
    }

    @GetMapping("/ciudades/{codigo_Ciudad}/edit")
    public String ciudadEditarForm(@PathVariable("codigo_Ciudad") int codigo_Ciudad, Model model) {
        Ciudad ciudad = ciudadRepository.darCiudad(codigo_Ciudad);
        if (ciudad != null) {
            model.addAttribute("ciudad", ciudad);
            return "ciudadEditar";
        } else {
            return "redirect:/ciudades";
        }
    }

    @PostMapping ("/ciudades/{codigo_Ciudad}/edit/save")
    public String ciudadEditarGuardar(@PathVariable ("codigo_Ciudad") int codigo_Ciudad, @ModelAttribute Ciudad ciudad){
        ciudadRepository.actualizarCiudad(codigo_Ciudad, ciudad.getNombre());
        return "redirect:/ciudades";
    }


    @GetMapping("/ciudades/{codigo_Ciudad}/delete")
    public String ciudadEliminar(@PathVariable ("codigo_Ciudad") int codigo_Ciudad){
        ciudadRepository.eliminarCiudad(codigo_Ciudad);
        return "redirect:/ciudades";
    }
}
