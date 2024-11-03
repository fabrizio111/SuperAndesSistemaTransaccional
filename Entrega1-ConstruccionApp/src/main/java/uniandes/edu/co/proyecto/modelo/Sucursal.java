package uniandes.edu.co.proyecto.modelo;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "sucursales")
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_sucursal")
    private int idSucursal;
    private String nombre;
    private int tamano;
    private String direccion;
    private String telefono;

    @ManyToOne
    @JoinColumn(name = "ciudad_ubicada", referencedColumnName = "codigo_Ciudad")
    private Ciudad ciudadUbicada;
    // Falta relacionar sucursal con Bodega

    @OneToMany
    // @JoinColumn(name = "sucursal_atendida", referencedColumnName = "idBodega")
    private List<Bodega> bodegas;

    public Sucursal(Integer idSucursal, String nombre, int tamano, String direccion, String telefono,
            Ciudad ciudadUbicada) {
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

    public Ciudad getCiudadUbicada() {
        return ciudadUbicada;
    }

    public void setCiudadUbicada(Ciudad ciudadUbicada) {
        this.ciudadUbicada = ciudadUbicada;
    }

    public List<Bodega> getBodegas() {
        return bodegas;
    }

    public void setBodegas(List<Bodega> bodegas) {
        this.bodegas = bodegas;
    }

}
