package uniandes.edu.co.demo.modelo;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

@Document(collection = "productos")
@ToString
public class Producto {

    @Id

    private String idProducto;
    private String nombre;
    private Integer costoBodega;
    private float precioUnitario;
    private String presentacion;
    private String cantidadPresentacion;
    private String unidadMedida;
    private String empacado;
    private String fechaExpiracion;
    private String codigoBarras;
    private List<String> proveedores;
    private List<String> bodegas;
    private List<String> sucursales;
    private Boolean perecedero;

    public Producto(String idProducto, String nombre, Integer costoBodega, float precioUnitario, String presentacion,
            String cantidadPresentacion, String unidadMedida, String empacado, String fechaExpiracion,
            String codigoBarras, List<String> proveedores, List<String> bodegas, List<String> sucursales,
            Boolean perecedero) {

        this.idProducto = idProducto;
        this.nombre = nombre;
        this.costoBodega = costoBodega;
        this.precioUnitario = precioUnitario;
        this.presentacion = presentacion;
        this.cantidadPresentacion = cantidadPresentacion;
        this.unidadMedida = unidadMedida;
        this.empacado = empacado;
        this.fechaExpiracion = fechaExpiracion;
        this.codigoBarras = codigoBarras;
        this.proveedores = proveedores;
        this.bodegas = bodegas;
        this.sucursales = sucursales;
        this.perecedero = perecedero;
    }

    public Producto() {
        ;
    }

    public String getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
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

    public String getFechaExpiracion() {
        return fechaExpiracion;
    }

    public void setFechaExpiracion(String fechaExpiracion) {
        this.fechaExpiracion = fechaExpiracion;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public String getCantidadPresentacion() {
        return cantidadPresentacion;
    }

    public void setCantidadPresentacion(String cantidadPresentacion) {
        this.cantidadPresentacion = cantidadPresentacion;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public String getEmpacado() {
        return empacado;
    }

    public void setEmpacado(String empacado) {
        this.empacado = empacado;
    }

    public List<String> getProveedores() {
        return proveedores;
    }

    public void setProveedores(List<String> proveedores) {
        this.proveedores = proveedores;
    }

    public List<String> getBodegas() {
        return bodegas;
    }

    public void setBodegas(List<String> bodegas) {
        this.bodegas = bodegas;
    }

    public List<String> getSucursales() {
        return sucursales;
    }

    public void setSucursales(List<String> sucursales) {
        this.sucursales = sucursales;
    }

    public Boolean getPerecedero() {
        return perecedero;
    }

    public void setPerecedero(Boolean perecedero) {
        this.perecedero = perecedero;
    }

}
