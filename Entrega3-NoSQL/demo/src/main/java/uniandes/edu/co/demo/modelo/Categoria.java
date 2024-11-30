package uniandes.edu.co.demo.modelo;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

@Document(collection = "categorias")
@ToString
public class Categoria {
    @Id
    private int Codigo;
    private String Nombre;
    private String Descripcion;
    private String Almacenamiento;
    private List<Producto> productos;

    public Categoria(int codigo, String nombre, String descripcion, String almacenamiento) {
        Nombre = nombre;
        Descripcion = descripcion;
        Almacenamiento = almacenamiento;
    }

    public Categoria() {
        ;
    }

    public Integer getCodigo() {
        return Codigo;
    }

    public void setCodigo(Integer codigo) {
        Codigo = codigo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public String getAlmacenamiento() {
        return Almacenamiento;
    }

    public void setAlmacenamiento(String almacenamiento) {
        Almacenamiento = almacenamiento;
    }

}
