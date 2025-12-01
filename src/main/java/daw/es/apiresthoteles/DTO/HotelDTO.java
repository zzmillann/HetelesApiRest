package daw.es.apiresthoteles.DTO;


import daw.es.apiresthoteles.entity.Categoria;
import daw.es.apiresthoteles.entity.Habitacion;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
public class HotelDTO {




    private String codigo;
    private String nombre;
    private String descripcion;
    private Boolean piscina;
    private String localidad;
    private String categoriacodigo;
    private String categorianombre;

}
