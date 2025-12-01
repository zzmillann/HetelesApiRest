package daw.es.apiresthoteles.repository;

import daw.es.apiresthoteles.entity.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HabitacionRepository extends JpaRepository<Habitacion,Long> {

List<Habitacion> findByHotel_CodigoAndTamanoGreaterThanAndPrecionocheBetween(String codigoHotel, int tamano, double precioMinimo, double precioMaximo);

List<Habitacion> findByHotel_Codigo(String hotel);

    Optional<Habitacion> findByCodigo(String codigo);

}
