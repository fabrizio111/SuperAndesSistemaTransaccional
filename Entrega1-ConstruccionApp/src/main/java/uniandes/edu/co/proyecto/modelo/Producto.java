package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @Column(name="codigo_barras")
    private String codigoBarras;
    private String nombre;
    @Column(name="costo_bodega")
    private Integer costoBodega;
    @Column(name="precio_unitario")
    private float precioUnitario;
    @Column(name="espacio_ocupado")
    private float espacioOcupado;
    @Column(name="peso_ocupado")
    private float pesoOcupado;
    @Column(name="fecha_expiracion")
    private String fechaExpiracion;

    @ManyToOne
    @JoinColumn(name = "categoria", referencedColumnName = "Codigo")
    private Categoria categoria;

    public Producto(String codigoBarras, String nombre, Integer costoBodega, float precioUnitario, float espacioOcupado,
            float pesoOcupado, String fechaExpiracion, Categoria categoria) {
        this.nombre = nombre;
        this.costoBodega = costoBodega;
        this.precioUnitario = precioUnitario;
        this.espacioOcupado = espacioOcupado;
        this.pesoOcupado = pesoOcupado;
        this.fechaExpiracion = fechaExpiracion;
        this.categoria = categoria;
    }

    public Producto() {
        ;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCostoBodega() {
        return costoBodega;
    }

    public void setCostoBodega(Integer costoBodega) {
        this.costoBodega = costoBodega;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(float precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public float getEspacioOcupado() {
        return espacioOcupado;
    }

    public void setEspacioOcupado(float espacioOcupado) {
        this.espacioOcupado = espacioOcupado;
    }

    public float getPesoOcupado() {
        return pesoOcupado;
    }

    public void setPesoOcupado(float pesoOcupado) {
        this.pesoOcupado = pesoOcupado;
    }

    public String getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(String fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void forEach(Object object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'forEach'");
    }

}
