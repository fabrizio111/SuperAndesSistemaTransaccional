package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "proveedores")
public class Proveedor {

    @Id
    private int NIT;
    private String nombre;
    private String direccion;

    public Proveedor(int NIT, String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public Proveedor() {
        ;
    }

    public int getNIT() {
        return NIT;
    }

    public void setNIT(int nIT) {
        NIT = nIT;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

}
