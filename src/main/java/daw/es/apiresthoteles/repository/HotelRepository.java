package daw.es.apiresthoteles.repository;

import daw.es.apiresthoteles.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HotelRepository extends JpaRepository<Hotel, Long> {


    List<Hotel> findByLocalidad(String localidad);
    List<Hotel> findByCategoria_Nombre(String nombre);

    Optional<Hotel> findHotelByCodigo(String codigo);
}
