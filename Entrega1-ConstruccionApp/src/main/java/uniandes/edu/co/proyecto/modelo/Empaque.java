package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="empaques")
public class Empaque {

    @EmbeddedId
    private EmpaquePK prod_codigo_barras;
    private String presentacion;
    private int cantidadPresentacion;
    private String unidadMedida;

    public Empaque(Producto producto, String presentacion, int cantidadPresentacion, String unidadMedida) {
        this.prod_codigo_barras = new EmpaquePK(producto);
        this.presentacion = presentacion;
        this.cantidadPresentacion = cantidadPresentacion;
        this.unidadMedida = unidadMedida;
    }
    public Empaque() {;}
    public EmpaquePK getProd_codigo_barras() {
        return prod_codigo_barras;
    }
    public void setProd_codigo_barras(EmpaquePK prod_codigo_barras) {
        this.prod_codigo_barras = prod_codigo_barras;
    }
    public String getPresentacion() {
        return presentacion;
    }
    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }
    public int getCantidadPresentacion() {
        return cantidadPresentacion;
    }
    public void setCantidadPresentacion(int cantidadPresentacion) {
        this.cantidadPresentacion = cantidadPresentacion;
    }
    public String getUnidadMedida() {
        return unidadMedida;
    }
    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

}
