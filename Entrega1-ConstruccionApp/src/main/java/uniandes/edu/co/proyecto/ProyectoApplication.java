package uniandes.edu.co.proyecto;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import uniandes.edu.co.proyecto.modelo.Ciudad;
import uniandes.edu.co.proyecto.modelo.Sucursal;
import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.repositorio.ProductoRepository;
import uniandes.edu.co.proyecto.repositorio.CiudadRepository;
import uniandes.edu.co.proyecto.repositorio.ProductoRepository;
import uniandes.edu.co.proyecto.repositorio.SucursalRepository;

@SpringBootApplication
public class ProyectoApplication implements CommandLineRunner {

	@Autowired
	private ProductoRepository productoRepository;

	// @Autowired
	// private CiudadRepository ciudadRepository;

	// public static void main(String[] args) {
	// SpringApplication.run(ProyectoApplication.class, args);
	// }

	// @Override
	// public void run( String ... arg){
	// Collection<Ciudad> ciudades = ciudadRepository.darCiudades();
	// {
	// for (Ciudad ciudad : ciudades) {
	// System.out.println(ciudad.getNombre());
	// }
	// }
	// }

	public static void main(String[] args) {
		SpringApplication.run(ProyectoApplication.class, args);
	}

	@Override
	public void run(String... arg) {
		Collection<Producto> productos = productoRepository.darProductos();
		{
			for (Producto producto : productos) {
				System.out.println(producto.getNombre());
			}
		}
	}

}
