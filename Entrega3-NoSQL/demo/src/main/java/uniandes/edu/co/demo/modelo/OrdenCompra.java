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
    private LocalDate fecha_esperada;
    private LocalDate fecha_entrega;
    private Enumeraciones.EstadosOrden estado;
    private List<Detalle> detalle;
    private List<String> proveedor;

    public OrdenCompra(int id_orden_compra, LocalDate fecha_creacion, LocalDate fecha_esperada, LocalDate fecha_entrega,
            Enumeraciones.EstadosOrden estado, List<Detalle> detalle, List<String> proveedor) {
        this.id_orden_compra = id_orden_compra;
        this.fecha_creacion = fecha_creacion;
        this.fecha_esperada = fecha_esperada;
        this.fecha_entrega = fecha_entrega;
        this.estado = estado;
        this.detalle = detalle;

    }

    public OrdenCompra() {
        ;
    }

    public List<Detalle> getDetalle() {
        return detalle;
    }

    public void setDetalle(List<Detalle> detalle) {
        this.detalle = detalle;
    }

    public List<String> getProveedor() {
        return proveedor;
    }

    public void setProveedor(List<String> proveedor) {
        this.proveedor = proveedor;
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

    public LocalDate getFecha_esperada() {
        return fecha_esperada;
    }

    public void setFecha_esperada(LocalDate fecha_esperada) {
        this.fecha_esperada = fecha_esperada;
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

}
