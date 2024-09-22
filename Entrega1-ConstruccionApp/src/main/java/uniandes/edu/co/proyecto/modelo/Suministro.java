package uniandes.edu.co.proyecto.modelo;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;


@Entity
@Table(name = "suministros")
public class Suministro {

    @EmbeddedId
    private SuministroPK suministro;

    public Suministro()
    {;}

    public Suministro(Producto producto, Proveedor proveedor)
    {
        this.suministro = new SuministroPK(producto, proveedor);
    }

    public SuministroPK getSuministroPK() {
        return suministro;
    }

    public void setSuministroPK(SuministroPK suministro) {
        this.suministro = suministro;
    }
}
