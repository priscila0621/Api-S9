package ni.edu.uam.registro_api.modelos;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "carreras")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString


public class Carrera {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id_carrera")
    private Long Id;
    @Column(name="nombre_carrera",nullable = false, length=100)
    private String Nombre;
    @Column(name="descripcion_carrera", nullable = false, length=255)
    private String descripcion;
    @Column(name="costo_carrera", nullable = false)
    private double costo;
}
