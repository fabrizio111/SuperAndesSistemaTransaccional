package uniandes.edu.co.proyecto.modelo;
import java.io.Serializable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class EmpaquePK implements Serializable {

    @ManyToOne
    @JoinColumn(name = "prod_codigo_barras", referencedColumnName = "codigo_Barras")
    private Producto prod_codigo_barras;

    public EmpaquePK() {
        super();
    }

    public EmpaquePK(Producto producto) {
        super();
        this.prod_codigo_barras=producto;
    }

    public Producto getProd_codigo_barras() {
        return prod_codigo_barras;
    }

    public void setProd_codigo_barras(Producto producto) {
        this.prod_codigo_barras = producto;
    }

}
