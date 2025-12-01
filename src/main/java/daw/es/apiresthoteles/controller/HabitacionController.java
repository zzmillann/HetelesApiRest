package daw.es.apiresthoteles.controller;


import daw.es.apiresthoteles.DTO.HabitacionDTO;
import daw.es.apiresthoteles.repository.HabitacionRepository;
import daw.es.apiresthoteles.service.HabitacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/habitaciones")
@RequiredArgsConstructor
public class HabitacionController {



    private final HabitacionService habitacionService;


    @GetMapping
    public ResponseEntity<List<HabitacionDTO>> findall() {
        return ResponseEntity.ok(habitacionService.findAll());
    }

    @GetMapping("/{codigo}")
    public ResponseEntity<List<HabitacionDTO>> buscarPorCodigoHotel(@PathVariable String codigo) {
        return ResponseEntity.ok(habitacionService.finHabitacionByHotelCodigo(codigo));
    }




    @PutMapping("/{codigo}")
    public ResponseEntity<HabitacionDTO> updateHabitacion(@PathVariable String codigo , @RequestBody HabitacionDTO habitacionDTO) {
        return ResponseEntity.ok(habitacionService.update(codigo, habitacionDTO));
    }




    @PatchMapping("/{codigo}/ocupar")
public ResponseEntity<HabitacionDTO> ocuparHabitacion(@PathVariable String codigo, @RequestBody HabitacionDTO habitacionDTO) {
        return ResponseEntity.ok(habitacionService.updateHabitacionOcupada(codigo, habitacionDTO));
    }


    @GetMapping("/{codigo}/buscar")
    public ResponseEntity<List<HabitacionDTO>> buscarPorCodigoHotelTamanoPrecio(@PathVariable String codigo ,
                                                                                @RequestParam(required = false) Integer tamano ,
                                                                                @RequestParam (required = false) Double preciomin,
                                                                                @RequestParam (required = false) Double preciomax) {
        return ResponseEntity.ok(habitacionService.findByHotelTamanoPrecio(codigo, tamano, preciomin, preciomax));
    }


    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @PostMapping("/{codigoHotel}")
    public ResponseEntity<HabitacionDTO> savebyHotelCodigo(@PathVariable String codigoHotel, @RequestBody HabitacionDTO habitacionDTO) {
         return ResponseEntity.status(HttpStatus.CREATED).body(habitacionService.savebyHotelCodigo(codigoHotel, habitacionDTO));
    }


    @PostMapping("/{codigo}/borrar")
    public void deleteByCodigo(@PathVariable String codigo) {
        habitacionService.deleteByCodigo(codigo);

    }

}
