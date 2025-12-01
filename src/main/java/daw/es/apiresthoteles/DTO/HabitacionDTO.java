package daw.es.apiresthoteles.DTO;


import daw.es.apiresthoteles.entity.Hotel;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
public class HabitacionDTO {




    private String codigo;
    private Integer tamano;
    private Boolean doble;
    private Double precionoche;
    private Boolean incluye_desayuno;
    private Boolean ocupada;





}
