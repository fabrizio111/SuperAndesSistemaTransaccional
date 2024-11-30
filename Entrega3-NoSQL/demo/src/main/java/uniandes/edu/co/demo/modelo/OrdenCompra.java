package uniandes.edu.co.demo.modelo;

import java.util.List;
import java.time.LocalDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

@Document(collection = "ordenes_compras")
@ToString
public class OrdenCompra {

    @Id

    private int id_orden_compra;
    private LocalDate fecha_creacion;
    private LocalDate fecha_entrega;
    private Enumeraciones.EstadosOrden estado;
    private List<Compra> compras;

    public OrdenCompra(int id_orden_compra, LocalDate fecha_creacion, LocalDate fecha_entrega,
            Enumeraciones.EstadosOrden estado, List<Compra> compras) {
        this.id_orden_compra = id_orden_compra;
        this.fecha_creacion = fecha_creacion;
        this.fecha_entrega = fecha_entrega;
        this.estado = estado;
        this.compras = compras;

    }

    public int getId() {
        return id_orden_compra;
    }

    public void setId_orden_compra(int id_orden_compra) {
        this.id_orden_compra = id_orden_compra;
    }

    public LocalDate getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(LocalDate fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public LocalDate getFecha_entrega() {
        return fecha_entrega;
    }

    public void setFecha_entrega(LocalDate fecha_entrega) {
        this.fecha_entrega = fecha_entrega;
    }

    public Enumeraciones.EstadosOrden getEstado() {
        return estado;
    }

    public void setEstado(Enumeraciones.EstadosOrden estado) {
        this.estado = estado;
    }

    public int getId_orden_compra() {
        return id_orden_compra;
    }

    public List<Producto> getProductos() {
        return compras.stream().map(compra -> compra.getCompraPK().getProducto()).toList();
    }

    public List<Compra> getCompras() {
        return compras;
    }

    public void setCompras(List<Compra> compras) {
        this.compras = compras;
    }

}
