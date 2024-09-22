package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="ciudades")
public class Ciudad {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int codigo_Ciudad;
    private String nombre;

    public Ciudad(Integer codigo_Ciudad, String nombre) {
        this.codigo_Ciudad = codigo_Ciudad;
        this.nombre = nombre;
    }

    public Ciudad()
    {;}

    public Integer getCodigo_Ciudad() {
        return codigo_Ciudad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setCodigo_Ciudad(Integer codigo_Ciudad) {
        this.codigo_Ciudad = codigo_Ciudad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


}
