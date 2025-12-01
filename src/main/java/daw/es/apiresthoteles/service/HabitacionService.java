package daw.es.apiresthoteles.service;


import daw.es.apiresthoteles.DTO.HabitacionDTO;
import daw.es.apiresthoteles.DTO.HotelDTO;
import daw.es.apiresthoteles.entity.Categoria;
import daw.es.apiresthoteles.entity.Habitacion;
import daw.es.apiresthoteles.entity.Hotel;
import daw.es.apiresthoteles.exception.HabitacionNotFoundException;
import daw.es.apiresthoteles.repository.HabitacionRepository;
import daw.es.apiresthoteles.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class HabitacionService {

private final HabitacionRepository habitacionRepository;
private final HotelRepository hotelRepository;



public List<HabitacionDTO> findAll() {
    List<Habitacion> habitaciones = habitacionRepository.findAll();

    return toDTOList(habitaciones);
}

public List<HabitacionDTO> findByHotelTamanoPrecio( String codigo, Integer tamano, Double preciomin ,Double preciomax ) {

    List<Habitacion> habitaciones = habitacionRepository.findByHotel_CodigoAndTamanoGreaterThanAndPrecionocheBetween(codigo, tamano, preciomin, preciomax);
    return toDTOList(habitaciones);




}


public HabitacionDTO savebyHotelCodigo( String codigoHotel, HabitacionDTO habitacionDTO) {

 Hotel hotel = hotelRepository.findHotelByCodigo(codigoHotel)
         .orElseThrow(() -> new HabitacionNotFoundException("Hotel no encontrado"));

    Habitacion habitacion = toEntity(habitacionDTO);
    habitacion.setHotel(hotel);
    return toDTO(habitacionRepository.save(habitacion));


}


public HabitacionDTO updateHabitacionOcupada( String codigo, HabitacionDTO habitacionDTO) {
    Habitacion habitacion = habitacionRepository.findByCodigo(codigo)
            .orElseThrow(() -> new HabitacionNotFoundException("Habitacion no encontrada"));

    habitacion.setOcupada(habitacionDTO.getOcupada());

    return toDTO(habitacionRepository.save(habitacion));


}


public HabitacionDTO update (String codigo, HabitacionDTO habitacionDTO) {
    Habitacion habitacion = habitacionRepository.findByCodigo(codigo)
            .orElseThrow(() -> new RuntimeException("Habitacion no encontrada"));

    habitacion.setTamano(habitacionDTO.getTamano());
    habitacion.setDoble(habitacionDTO.getDoble());
    habitacion.setPrecionoche(habitacionDTO.getPrecionoche());
    habitacion.setIncluye_desayuno(habitacionDTO.getIncluye_desayuno());
    habitacion.setOcupada(habitacionDTO.getOcupada());

    return toDTO(habitacionRepository.save(habitacion));
}


public void deleteByCodigo( String codigo) {
   Habitacion habitacion = habitacionRepository.findByCodigo(codigo)
           .orElseThrow(() -> new HabitacionNotFoundException("Habitacion no encontrada con codigo: " + codigo));
    habitacionRepository.delete(habitacion);
}


public List<HabitacionDTO> finHabitacionByHotelCodigo( String hotelCodigo) {
    List<Habitacion> habitaciones = habitacionRepository.findByHotel_Codigo(hotelCodigo);
    return toDTOList(habitaciones);
}

    public Habitacion toEntity(HabitacionDTO habitacionDTO) {

        return Habitacion.builder()
                .codigo(habitacionDTO.getCodigo())
                .tamano(habitacionDTO.getTamano())
                .doble(habitacionDTO.getDoble())
                .precionoche(habitacionDTO.getPrecionoche())
                .incluye_desayuno(habitacionDTO.getIncluye_desayuno())
                .ocupada(habitacionDTO.getOcupada())
                .build();

    }



    public List<HabitacionDTO> toDTOList(List<Habitacion> habitaciones) {
        return habitaciones.stream()
                .map(this::toDTO)      // llama a toDTO en cada Hotel
                .collect(Collectors.toList());
    }

    // Convertir lista de DTOs a lista de entidades
    public List<Habitacion> toEntityList(List<HabitacionDTO> habitacionDTOS) {
        return habitacionDTOS.stream()
                .map(this::toEntity)   // llama a toEntity en cada HotelDTO
                .collect(Collectors.toList());
    }


    public HabitacionDTO toDTO(Habitacion habitacion) {


        return HabitacionDTO.builder()
                .codigo(habitacion.getCodigo())
                .tamano(habitacion.getTamano())
                .doble(habitacion.getDoble())
                .precionoche(habitacion.getPrecionoche())
                .incluye_desayuno(habitacion.getIncluye_desayuno())
                .ocupada(habitacion.getOcupada())
                .build();

    }
}
