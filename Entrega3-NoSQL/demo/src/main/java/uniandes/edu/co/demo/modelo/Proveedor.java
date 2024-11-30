package uniandes.edu.co.demo.modelo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

@Document(collection = "proveedores")
@ToString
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
