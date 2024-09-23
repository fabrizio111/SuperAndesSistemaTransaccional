package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private String codigoBarras;
    private String nombre;
    private float costoBodega;
    private float precioUnitario;
    private String presentacion;
    private String especificacionEmpaque;
    private String espacioOcupado;
    private String pesoOcupado;
    private String fechaExpiracion;

    @ManyToOne
    @JoinColumn(name = "codigo_categoria", referencedColumnName = "Codigo")
    private Categoria categoria;

    public Producto(String codigoBarras, String nombre, float costoBodega, float precioUnitario, String presentacion,
            String especificacionEmpaque, String espacioOcupado,
            String pesoOcupado, String fechaExpiracion, Categoria categoria) {
        this.nombre = nombre;
        this.costoBodega = costoBodega;
        this.precioUnitario = precioUnitario;
        this.presentacion = presentacion;
        this.especificacionEmpaque = especificacionEmpaque;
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

    public double getCostoBodega() {
        return costoBodega;
    }

    public void setCostoBodega(float costoBodega) {
        this.costoBodega = costoBodega;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(float precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public String getEspecificacionEmpaque() {
        return especificacionEmpaque;
    }

    public void setEspecificacionEmpaque(String especificacionEmpaque) {
        this.especificacionEmpaque = especificacionEmpaque;
    }

    public String getEspacioOcupado() {
        return espacioOcupado;
    }

    public void setEspacioOcupado(String espacioOcupado) {
        this.espacioOcupado = espacioOcupado;
    }

    public String getPesoOcupado() {
        return pesoOcupado;
    }

    public void setPesoOcupado(String pesoOcupado) {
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

}
