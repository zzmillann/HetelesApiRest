package daw.es.apiresthoteles.controller;


import daw.es.apiresthoteles.DTO.HotelDTO;
import daw.es.apiresthoteles.entity.Hotel;
import daw.es.apiresthoteles.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.ResponseEntity.ok;

@RestController
@RequestMapping("/api/hoteles")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;



    @GetMapping
    public ResponseEntity<List<HotelDTO>> buscarHotels() {

       return ResponseEntity.ok(hotelService.findAll());

    }


    @GetMapping("/buscar")
    public ResponseEntity<List<HotelDTO>> buscarHotelsPorCategoria(@RequestParam(required = false) String categoria,
                                                                   @RequestParam(required = false) String localidad) {

       return ok(hotelService.buscarhoteles(categoria,localidad));

    }

    @PostMapping
    public void saveHotel(@RequestBody HotelDTO hotelDTO) {
        hotelService.save(hotelDTO);
    }

    @PostMapping("/{codigo}/editar" )
    public void editarHotel(@PathVariable String codigo, @RequestBody HotelDTO hotelDTO) {
        hotelService.updateHotel(codigo, hotelDTO);
    }


    @GetMapping("/{codigo}" )
    public ResponseEntity<HotelDTO> getHotelByCodigo( @PathVariable String codigo) {
        HotelDTO hotelDTO = hotelService.findByCodigo(codigo);
        return ResponseEntity.ok(hotelDTO);

    }


}
