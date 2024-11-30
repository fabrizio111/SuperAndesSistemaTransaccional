package uniandes.edu.co.demo.modelo;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

@Document(collection = "sucursales")
@ToString
public class Sucursal {

    @Id
    private int idSucursal;
    private String nombre;
    private int tamano;
    private String direccion;
    private String telefono;
    private String ciudadUbicada;
    private List<Bodega> bodegas;
    private List<Inventario> inventarios;
    private List<OrdenCompra> ordenesCompra;

    public Sucursal(Integer idSucursal, String nombre, int tamano, String direccion, String telefono,
            String ciudadUbicada) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.direccion = direccion;
        this.telefono = telefono;
        this.ciudadUbicada = ciudadUbicada;

    }

    public Sucursal() {
        ;
    }

    public Integer getIdSucursal() {
        return idSucursal;
    }

    public void setIdSucursal(Integer idSucursal) {
        this.idSucursal = idSucursal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getTamano() {
        return tamano;
    }

    public void setTamano(Integer tamano) {
        this.tamano = tamano;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCiudadUbicada() {
        return ciudadUbicada;
    }

    public void setCiudadUbicada(String ciudadUbicada) {
        this.ciudadUbicada = ciudadUbicada;
    }

    public List<Bodega> getBodegas() {
        return bodegas;
    }

    public void setBodegas(List<Bodega> bodegas) {
        this.bodegas = bodegas;
    }

    public List<Inventario> getInventarios() {
        return inventarios;
    }

    public void setInventarios(List<Inventario> inventarios) {
        this.inventarios = inventarios;
    }

    public List<OrdenCompra> getOrdenesCompra() {
        return ordenesCompra;
    }

    public void setOrdenesCompra(List<OrdenCompra> ordenesCompra) {
        this.ordenesCompra = ordenesCompra;
    }

}
