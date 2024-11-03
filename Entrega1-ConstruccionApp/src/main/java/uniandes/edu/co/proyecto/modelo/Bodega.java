package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// Orden: 
// 1. Cambiar estado a entregada. 2 Tabla intermedia actuwlizar fecha 3. Sacar todos los productos de la orden de compra
// 4. Registrar los productos en la bodega 
// FIN

@Entity
@Table(name = "bodegas")
public class Bodega {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="id_bodega")
    private int idBodega;
    private String nombre;
    private int tamano;
    @Column(name="capacidad_total")
    private int capacidadTotal;

    @ManyToOne
    @JoinColumn(name = "sucursal_atendida", referencedColumnName = "id_sucursal")
    private Sucursal sucursalAtendida;

    public Bodega(String nombre, int tamano, int capacidadTotal, Sucursal sucursalAtendida) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.capacidadTotal = capacidadTotal;
        this.sucursalAtendida = sucursalAtendida;
    }

    public Bodega() {
        ;
    }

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

    public int getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(int capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

}