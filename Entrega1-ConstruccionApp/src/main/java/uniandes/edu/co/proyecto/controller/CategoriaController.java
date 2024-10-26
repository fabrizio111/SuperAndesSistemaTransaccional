package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;

import uniandes.edu.co.proyecto.modelo.Categoria;
import uniandes.edu.co.proyecto.repositorio.CategoriaRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping("/categorias")
    public String categorias(Model model) {
        try {
            Collection<Categoria> categorias = categoriaRepository.darCategorias();
            model.addAttribute("categorias", categorias);
            return "categorias";
        } catch (Exception e) {
            model.addAttribute("error", "Error al obtener las categorias");
            return "errorListado";
        }
    }

    @GetMapping("/categorias/new")
    public String categoriaForm(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categoriaNuevo";
    }

    @PostMapping("/categorias/new/save")
    public String categoriaGuardar(@ModelAttribute Categoria categoria) {
        categoriaRepository.insertCategoria(categoria.getNombre(), categoria.getDescripcion(),
                categoria.getAlmacenamiento());
        return "redirect:/categorias";
    }

    @GetMapping("/categorias/buscar")
    public String buscarCategoria(@RequestParam(value = "codigo", required = false) Integer codigo,
                                  @RequestParam(value = "nombre", required = false) String nombre,
                                  Model model) {
        Collection<Categoria> categorias = null;
        if (codigo != null) {
            categorias = categoriaRepository.buscarPorCodigo(codigo);
        } else if (nombre != null && !nombre.isEmpty()) {
            categorias = categoriaRepository.buscarPorNombre(nombre);
        }
        model.addAttribute("categorias", categorias);
        return "categoriaDetalle";
    }


    @GetMapping("/categorias/{Codigo}/delete")
    public String categoriaEliminar(@PathVariable("Codigo") int Codigo) {
        categoriaRepository.eliminarCategoria(Codigo);
        return "redirect:/categorias";
    }
}
