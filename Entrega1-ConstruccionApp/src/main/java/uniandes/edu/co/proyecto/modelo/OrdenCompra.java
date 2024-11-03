package uniandes.edu.co.proyecto.modelo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "\"ordenes_compras\"")
public class OrdenCompra {

    @Id
    @Column(name = "\"id_orden_compra\"")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id_orden_compra;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha_creacion;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha_entrega;

    @Enumerated(EnumType.STRING)
    private Enumeraciones.EstadosOrden estado;

    @ManyToOne
    @JoinColumn(name = "sucursal_asociada", referencedColumnName = "id_sucursal")
    private Sucursal sucursal_asociada;

    @Column(name= "sucursal_asociada", updatable = false, insertable = false)
    private int sucursal_id;

    
    @ManyToOne
    @JoinColumn(name = "proveedor_asociado", referencedColumnName = "NIT")
    private Proveedor proveedor_asociado;
    
    public int getSucursal_id() {
        return sucursal_id;
    }

    @OneToMany
    private List<Compra> compras;

    public OrdenCompra() {
        ;
    }

    public OrdenCompra(int id_orden_compra, LocalDate fecha_creacion, LocalDate fecha_entrega,
            Enumeraciones.EstadosOrden estado,
            Sucursal sucursal_asociada, Proveedor proveedor_asociado) {
        this.id_orden_compra = id_orden_compra;
        this.fecha_creacion = fecha_creacion;
        this.fecha_entrega = fecha_entrega;
        this.estado = estado;
        this.sucursal_asociada = sucursal_asociada;
        this.proveedor_asociado = proveedor_asociado;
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

    public Sucursal getSucursal_asociada() {
        return sucursal_asociada;
    }

    public void setSucursal_asociada(Sucursal sucursal_asociada) {
        this.sucursal_asociada = sucursal_asociada;
    }

    public Proveedor getProveedor_asociado() {
        return proveedor_asociado;
    }

    public void setProveedor_asociado(Proveedor proveedor_asociado) {
        this.proveedor_asociado = proveedor_asociado;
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
