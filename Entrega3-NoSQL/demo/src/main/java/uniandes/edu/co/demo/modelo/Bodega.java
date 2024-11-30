package uniandes.edu.co.demo.modelo;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.aggregation.BooleanOperators.Or;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

// Orden: 
// 1. Cambiar estado a entregada. 2 Tabla intermedia actuwlizar fecha 3. Sacar todos los productos de la orden de compra
// 4. Registrar los productos en la bodega 
// FIN

@Document(collection = "bodegas")
@ToString
public class Bodega {
    @Id
    private int idBodega;
    private String nombre;
    private int tamano;
    private int capacidadTotal;
    private List<OrdenCompra> ordenesCompra;
    // private List<Inventario> inventario;

    public Bodega(String nombre, int tamano, int capacidadTotal) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.capacidadTotal = capacidadTotal;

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

    public int getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(int capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

}