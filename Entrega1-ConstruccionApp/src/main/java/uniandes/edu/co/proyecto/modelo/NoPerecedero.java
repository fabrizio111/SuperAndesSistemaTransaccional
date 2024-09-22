package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

@Entity
@Table(name = "no_perecederos")
public class NoPerecedero {

    @EmbeddedId
    private NoPerecederoPK codigo_categoria;

    @Enumerated(EnumType.STRING)
    private Enumeraciones.TipoNoPerecedero tipo_no_perecedero;

    public NoPerecedero()
    {;}

    public NoPerecedero(Categoria categoria, Enumeraciones.TipoNoPerecedero tipo_no_perecedero)
    {
        this.codigo_categoria = new NoPerecederoPK(categoria);
        this.tipo_no_perecedero = tipo_no_perecedero;
    }

    public NoPerecederoPK getProd_codigo_barras() {
        return codigo_categoria;
    }

    public void setProd_codigo_barras(NoPerecederoPK codigo_categoria) {
        this.codigo_categoria = codigo_categoria;
    }

    public Enumeraciones.TipoNoPerecedero getTipo_no_perecedero() {
        return tipo_no_perecedero;
    }

    public void setTipo_no_perecedero(Enumeraciones.TipoNoPerecedero tipo_no_perecedero) {
        this.tipo_no_perecedero = tipo_no_perecedero;
    }

}
