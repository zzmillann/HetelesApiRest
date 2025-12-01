package daw.es.apiresthoteles.entity;


import jakarta.persistence.*;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "HABITACION")
@Getter
@Setter
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String codigo;

    private Integer tamano;
    private Boolean doble;
    @Column(name = "precio_noche")
    private Double precionoche;
    private Boolean incluye_desayuno;
    private Boolean ocupada;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

}