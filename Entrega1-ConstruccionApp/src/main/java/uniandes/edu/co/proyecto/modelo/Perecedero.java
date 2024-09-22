package uniandes.edu.co.proyecto.modelo;

import java.util.Date;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "perecederos")
public class Perecedero {

    @EmbeddedId
    private PerecederoPK codigo_categoria;
    private Date fecha_vencimiento;

    public Perecedero() 
    {;}

    public Perecedero(Categoria categoria, Date fecha_vencimiento) {
        this.codigo_categoria = new PerecederoPK(categoria);
        this.fecha_vencimiento = fecha_vencimiento;
    }

    public PerecederoPK getCodigo_categoria() {
        return codigo_categoria;
    }

    public void setCodigo_categoria(PerecederoPK codigo_categoria) {
        this.codigo_categoria = codigo_categoria;
    }

    public Date getFecha_vencimiento() {
        return fecha_vencimiento;
    }

    public void setFecha_vencimiento(Date fecha_vencimiento) {
        this.fecha_vencimiento = fecha_vencimiento;
    }

}
