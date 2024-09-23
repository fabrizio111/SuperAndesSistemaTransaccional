package uniandes.edu.co.proyecto.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import uniandes.edu.co.proyecto.modelo.InformacionContacto;
import uniandes.edu.co.proyecto.repositorio.InformacionContactoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class InformacionContactoController {
    @Autowired
    private InformacionContactoRepository informacionContactoRepository;

    @GetMapping("/contactos")
    public Collection<InformacionContacto> contactos() {
        return informacionContactoRepository.darInformacionContacto();
    }

    @PostMapping("/contactos/new/save")
    public ResponseEntity<String> contactoGuardar(@RequestBody InformacionContacto informacionContacto) {
        try {
            informacionContactoRepository.insertInformacionContacto(informacionContacto.getTelefono_contacto(),
                    informacionContacto.getNombre_contacto(), informacionContacto.getApellido_contacto());
            return new ResponseEntity<>("Contacto creado existosamente", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear el contacto", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @PostMapping("/contactos/{prov_NIT}/edit/save")
    public ResponseEntity<String> contactoEditarGuardar(@PathVariable("prov_NIT") int prov_NIT,
            @RequestBody InformacionContacto informacionContacto) {
        try {
            informacionContactoRepository.actualizarInformacionContacto(prov_NIT,
                    informacionContacto.getTelefono_contacto(), informacionContacto.getNombre_contacto(),
                    informacionContacto.getApellido_contacto());
            return new ResponseEntity<>("Contacto actualizado existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar el contacto", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/contactos/{prov_NIT}/delete")
    public ResponseEntity<String> contactoEliminar(@PathVariable("prov_NIT") int prov_NIT) {
        try {
            informacionContactoRepository.eliminarInformacionContacto(prov_NIT);
            return new ResponseEntity<>("Contacto eliminado existosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar el contacto", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
