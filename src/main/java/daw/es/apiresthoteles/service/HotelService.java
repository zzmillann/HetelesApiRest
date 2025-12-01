package daw.es.apiresthoteles.service;


import daw.es.apiresthoteles.DTO.HotelDTO;
import daw.es.apiresthoteles.entity.Categoria;
import daw.es.apiresthoteles.entity.Hotel;
import daw.es.apiresthoteles.exception.HotelNotFoundException;
import daw.es.apiresthoteles.repository.CategoriaRepository;
import daw.es.apiresthoteles.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class HotelService {

    private final HotelRepository hotelRepository;
    private final CategoriaRepository categoriaRepository;

    @GetMapping
    public List<HotelDTO> findAll() {
        List<Hotel> hotels = hotelRepository.findAll();

        return toDTOList(hotels);

    }


    @PostMapping
    public void save(HotelDTO hotelDTO) {
        Hotel hotel = toEntity(hotelDTO);

        Categoria categoria = categoriaRepository.findByCodigo(hotelDTO.getCategoriacodigo())
                .orElseThrow(() -> new HotelNotFoundException("Categoría no encontrada con codigo: " + hotelDTO.getCategoriacodigo()));

        hotel.setCategoria(categoria);
        hotelRepository.save(hotel);



    }


    public HotelDTO findByCodigo(String codigo) {
        Hotel hotel = hotelRepository.findHotelByCodigo(codigo)
                .orElseThrow(() -> new HotelNotFoundException("Hotel no encontrado con codigo: " + codigo));

        return toDTO(hotel);
    }

    @GetMapping
    public List<HotelDTO> buscarhoteles(String categorianombre, String localidad) {

        if(localidad != null) {
            List<Hotel> hoteles = hotelRepository.findByLocalidad(localidad);
            return toDTOList(hoteles);
        } else if(categorianombre != null) {
            List<Hotel> hoteles = hotelRepository.findByCategoria_Nombre(categorianombre);
            return toDTOList(hoteles);
        } else {
            List<Hotel> hoteles = hotelRepository.findAll();
            return toDTOList(hoteles);
        }



    }

    public HotelDTO updateHotel(String codigo, HotelDTO hotelDTO) {
        Hotel existingHotel = hotelRepository.findHotelByCodigo(codigo)
                .orElseThrow(() -> new HotelNotFoundException("Hotel no encontrado con id: " + codigo));

        existingHotel.setNombre(hotelDTO.getNombre());
        existingHotel.setDescripcion(hotelDTO.getDescripcion());
        existingHotel.setPiscina(hotelDTO.getPiscina());
        existingHotel.setLocalidad(hotelDTO.getLocalidad());

        Categoria categoria = categoriaRepository.findByCodigo(hotelDTO.getCategoriacodigo())
                .orElseThrow(() -> new HotelNotFoundException("Categoría no encontrada con id: " + hotelDTO.getCategoriacodigo()));
        existingHotel.setCategoria(categoria);

        Hotel updatedHotel = hotelRepository.save(existingHotel);
        return toDTO(updatedHotel);
    }

    public Hotel toEntity(HotelDTO hotelDTO) {
        Categoria categoria = categoriaRepository.findByCodigo(hotelDTO.getCategoriacodigo())
                .orElseThrow(() -> new HotelNotFoundException("Categoría no encontrada con id: " + hotelDTO.getCategoriacodigo()));

        return Hotel.builder()
                .codigo(hotelDTO.getCodigo())
                .nombre(hotelDTO.getNombre())
                .descripcion(hotelDTO.getDescripcion())
                .piscina(hotelDTO.getPiscina())
                .localidad(hotelDTO.getLocalidad())
                .categoria(categoria)
                .build();
    }



    public List<HotelDTO> toDTOList(List<Hotel> hoteles) {
        return hoteles.stream()
                .map(this::toDTO)      // llama a toDTO en cada Hotel
                .collect(Collectors.toList());
    }

    // Convertir lista de DTOs a lista de entidades
    public List<Hotel> toEntityList(List<HotelDTO> hotelDTOs) {
        return hotelDTOs.stream()
                .map(this::toEntity)   // llama a toEntity en cada HotelDTO
                .collect(Collectors.toList());
    }


    public HotelDTO toDTO(Hotel hotel) {


        return HotelDTO.builder()
                .codigo(hotel.getCodigo())
                .nombre(hotel.getNombre())
                .descripcion(hotel.getDescripcion())
                .piscina(hotel.getPiscina())
                .localidad(hotel.getLocalidad())
                .categoriacodigo(hotel.getCategoria().getCodigo())
                .categorianombre(hotel.getCategoria().getNombre())
                .build();
    }

}
