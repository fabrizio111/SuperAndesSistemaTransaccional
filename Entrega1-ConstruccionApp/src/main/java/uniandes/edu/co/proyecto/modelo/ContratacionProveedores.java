package uniandes.edu.co.proyecto.modelo;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "contratacion_proveedores")
public class ContratacionProveedores {

    @EmbeddedId
    private ContratacionProveedoresPK contrato;

    public ContratacionProveedores()
    {;}

    public ContratacionProveedores(Proveedor proveedor, Sucursal sucursal)
    {
        this.contrato = new ContratacionProveedoresPK(proveedor, sucursal);
    }

    public ContratacionProveedoresPK getContrato() {
        return contrato;
    }

    public void setContrato(ContratacionProveedoresPK contrato) {
        this.contrato = contrato;
    }

}