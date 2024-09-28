package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.Suministro;
import uniandes.edu.co.proyecto.modelo.SuministroPK;
import uniandes.edu.co.proyecto.repositorio.SuministroRepository;

@RestController
public class SuministroController {

    @Autowired
    private SuministroRepository suministroRepository;

    @GetMapping("/suministros")
    public ResponseEntity<Collection<Suministro>> suministros() {
        try {
            Collection<Suministro> suministros = suministroRepository.findAll();
            return ResponseEntity.ok(suministros);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/suministros/new/save")
    public ResponseEntity<?> createSuministro(@RequestBody Suministro suministro) {
        try {
            SuministroPK pk = suministro.getSuministroPK();
            String productoId = pk.getProducto().getCodigoBarras();
            Integer proveedorId = pk.getProveedor().getNIT();

            suministroRepository.insertarSuministro(productoId, proveedorId);
            Suministro nuevoSuministro = suministroRepository.findById(new SuministroPK(pk.getProducto(), pk.getProveedor())).orElse(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoSuministro);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear el suministro", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}