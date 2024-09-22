package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "bodegas")
public class Bodega {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int idBodega;
    private String nombre;
    private int tamano;

    @ManyToOne
    @JoinColumn(name = "sucursalAtendida", referencedColumnName = "idSucursal")
    private Sucursal sucursalAtendida;

    public Bodega(int idBodega, String nombre, int tamano, Sucursal sucursalAtendida) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.sucursalAtendida = sucursalAtendida;
    }

    public Bodega()
    {;}

    public int getIdBodega() {
        return idBodega;
    }

    public void setIdBodega(int idBodega) {
        this.idBodega = idBodega;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTamano() {
        return tamano;
    }

    public void setTamano(int tamano) {
        this.tamano = tamano;
    }

    public Sucursal getSucursalAtendida() {
        return sucursalAtendida;
    }

    public void setSucursalAtendida(Sucursal sucursalAtendida) {
        this.sucursalAtendida = sucursalAtendida;
    }

}
