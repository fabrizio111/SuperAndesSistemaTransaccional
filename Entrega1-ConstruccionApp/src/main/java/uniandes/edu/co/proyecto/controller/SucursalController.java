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
import uniandes.edu.co.proyecto.repositorio.CiudadRepository;
import uniandes.edu.co.proyecto.repositorio.SucursalRepository;
import uniandes.edu.co.proyecto.repositorio.ProductoRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SucursalController {
    @Autowired
    private SucursalRepository sucursalRepository;

    @Autowired
    private CiudadRepository ciudadRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping("/sucursales")
    public String sucursales(Model model, String codigoBarras, String nombreProd) {
        model.addAttribute("productos", productoRepository.darProductos());
        if ((codigoBarras == null || codigoBarras.equals("")) && (nombreProd == null || nombreProd.equals(""))) {
            Collection<Sucursal> sucursales = sucursalRepository.darSucursales();
            model.addAttribute("sucursales", sucursales);
        } else {
            model.addAttribute("sucursales", sucursalRepository.mostrarSucursalesDisponibilidadProducto(codigoBarras, nombreProd));
        }
        return "sucursales";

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

    @GetMapping("/sucursales/new")
    public String sucursalForm(Model model) {
        model.addAttribute("sucursal", new Sucursal());
        model.addAttribute("ciudades", ciudadRepository.darCiudades());
        return "sucursalNuevo";
    }


    @PostMapping("/sucursales/new/save")
    public String sucursalGuardar(@ModelAttribute Sucursal sucursal) {
        sucursalRepository.insertSucursal(sucursal.getNombre(), sucursal.getTamano(), sucursal.getDireccion(),
                sucursal.getTelefono(), sucursal.getCiudadUbicada().getCodigo_Ciudad());
        return "redirect:/sucursales";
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
    public String sucursalBorrar(@PathVariable("idSucursal") int idSucursal) {
        sucursalRepository.eliminarSucursal(idSucursal);
        return "redirect:/sucursales";
    }
}
