package uniandes.edu.co.proyecto.servicios;
import org.springframework.stereotype.Service;
import uniandes.edu.co.proyecto.repositorio.AlmacenamientoProductoRepository;

import jakarta.transaction.Transactional;

@Service
public class AlmacenamientoProductoServicio {
    private AlmacenamientoProductoRepository almacenamientoProductoRepository;

    public AlmacenamientoProductoServicio(AlmacenamientoProductoRepository almacenamientoProductoRepository) {
        this.almacenamientoProductoRepository = almacenamientoProductoRepository;
    }

    @Transactional
    public void insertAlmacenamientoProducto(int idBodega, String codigoBarras, float costoPromedioProducto, int capacidadBodProd, int puntoReorden) {
        almacenamientoProductoRepository.insertAlmacenamientoProducto(idBodega, codigoBarras, costoPromedioProducto, capacidadBodProd, puntoReorden);
    }

}
