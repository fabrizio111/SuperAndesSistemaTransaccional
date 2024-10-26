package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    @Query(value = "SELECT * FROM categorias", nativeQuery = true)
    Collection<Categoria> darCategorias();

    @Query(value = "SELECT * FROM categorias WHERE Nombre LIKE '%' || :Nombre || '%'", nativeQuery = true)
    Collection<Categoria> buscarPorNombre(@Param("Nombre") String Nombre);

    @Query(value = "SELECT * FROM categorias WHERE Codigo = :Codigo", nativeQuery = true)
    Collection<Categoria> buscarPorCodigo(@Param("Codigo") int Codigo);


    @Modifying
    @Transactional
    @Query(value = "INSERT INTO categorias (Codigo, Nombre, Descripcion, Almacenamiento) VALUES (secuencia_categorias.NEXTVAL, :Nombre, :Descripcion, :Almacenamiento)", nativeQuery = true)
    void insertCategoria(@Param("Nombre") String Nombre, @Param("Descripcion") String Descripcion,
            @Param("Almacenamiento") String Almacenamiento);

    @Modifying
    @Transactional
    @Query(value = "UPDATE categorias SET Nombre = :Nombre, Descripcion = :Descripcion, Almacenamiento = :Almacenamiento WHERE Codigo = :Codigo", nativeQuery = true)
    void actualizarCategoria(@Param("Codigo") int Codigo, @Param("Nombre") String Nombre,
            @Param("Descripcion") String Descripcion, @Param("Almacenamiento") String Almacenamiento);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM categorias WHERE Codigo = :Codigo", nativeQuery = true)
    void eliminarCategoria(@Param("Codigo") int Codigo);

}
