package uniandes.edu.co.proyecto.modelo;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class NoPerecederoPK implements Serializable {

    @ManyToOne
    @JoinColumn(name = "codigo_categoria", referencedColumnName = "Codigo")
    private Categoria codigo_categoria;

    public NoPerecederoPK() {
        super();
    }

    public NoPerecederoPK(Categoria categoria) {
        super();
        this.codigo_categoria = categoria;
    }

    public Categoria getCodigo_categoria() {
        return codigo_categoria;
    }

    public void setCodigo_categoria(Categoria codigo_categoria) {
        this.codigo_categoria = codigo_categoria;
    }

    
}
