package daw.es.apiresthoteles.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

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
    private Double precio_noche;
    private Boolean incluye_desayuno;
    private Boolean ocupada;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

}