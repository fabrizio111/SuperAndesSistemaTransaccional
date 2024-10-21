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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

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

    public ResponseEntity<Collection<Categoria>>categorias() {
        try {
            Collection<Categoria> categorias = categoriaRepository.darCategorias();
            return ResponseEntity.ok(categorias);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/categorias/{codigo_Categoria}")
    public ResponseEntity<Categoria> categoria(@PathVariable("codigo_Categoria") int codigo) {
        try {
            Categoria categoria = categoriaRepository.darCategoria(codigo);
            return ResponseEntity.ok(categoria);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @PostMapping("/categorias/new/save")
    public ResponseEntity<String> categoriaGuardar(@RequestBody Categoria categoria) {
        try {
            categoriaRepository.insertCategoria(categoria.getNombre(), categoria.getDescripcion(),
                    categoria.getAlmacenamiento());
            return new ResponseEntity<>("Categoria creada existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear la categoria", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/categorias/{codigo_Categoria}/edit/save")
    public ResponseEntity<String> categoriaEditarGuardar(@PathVariable("codigo_Categoria") int codigo_Categoria,
            @RequestBody Categoria categoria) {
        try {
            categoriaRepository.actualizarCategoria(codigo_Categoria, categoria.getNombre(), categoria.getDescripcion(),
                    categoria.getAlmacenamiento());
            return new ResponseEntity<>("Categoria actualizada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar la categoria", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/categorias/{codigo_Categoria}/delete")
    public ResponseEntity<String> categoriaEliminar(@PathVariable("codigo_Categoria") int codigo_Categoria) {
        try {
            categoriaRepository.eliminarCategoria(codigo_Categoria);
            return new ResponseEntity<>("Categoria eliminada existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar la categoria", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }
}
