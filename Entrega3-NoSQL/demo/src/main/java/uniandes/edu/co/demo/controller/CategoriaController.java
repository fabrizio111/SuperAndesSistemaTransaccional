package uniandes.edu.co.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.demo.modelo.Categoria;
import uniandes.edu.co.demo.repository.CategoriaRepository;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;

    // Crear una nueva categoria
    @PostMapping("/new/save")
    public ResponseEntity<String> crearCategoria(@RequestBody Categoria categoria) {
        try {
            categoriaRepository.save(categoria);
            return new ResponseEntity<>("Categoria creada exitosamente", HttpStatus.CREATED);
        } catch (Exception e) {;
            return new ResponseEntity<>("Error al crear la categoria: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Actualizar una categoria existente
    @PostMapping("/{id}/edit/save")
    public ResponseEntity<String> actualizarCategoria(@PathVariable("id") int id, @RequestBody Categoria categoria) {
        try {
            categoriaRepository.actualizarCategoria(
                id,
                categoria.getNombre(),
                categoria.getDescripcion(),
                categoria.getAlmacenamiento(),
                categoria.getPerecedero(),
                categoria.getProductos()
            );
            return new ResponseEntity<>("Categoria actualizada exitosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar la categoria: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Obtener todas las categorias
    @GetMapping("")
    public ResponseEntity<List<Categoria>> obtenerTodasLasCategorias() {
        try {
            List<Categoria> categorias = categoriaRepository.buscarTodasLasCategorias();
            return ResponseEntity.ok(categorias);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Obtener una categoria por ID
    @GetMapping("/{id}")
    public ResponseEntity<List<Categoria>> obtenerCategoriaPorId(@PathVariable("id") int id) {
        try {
            List<Categoria> categorias = categoriaRepository.buscarPorId(id);
            if (categorias != null && !categorias.isEmpty()) {
                return ResponseEntity.ok(categorias);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // Eliminar una categoria por su ID
    @DeleteMapping("/{id}/delete")
    public ResponseEntity<String> eliminarCategoria(@PathVariable("id") int id) {
        try {
            categoriaRepository.eliminarCategoriaPorId(id);
            return new ResponseEntity<>("Categoria eliminada exitosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar la categoria: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}
