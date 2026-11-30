package org.iesch.ad.practicaRepasoJpa.models;

import jakarta.persistence.*;
// import lombok.AllArgsConstructor;
import lombok.Getter;
// import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Departamento {

    // Hacemos el id autoincremental y que sea la clave primaria de la entidad Departamento

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;
    private String ubicacion;
    private Double presupuesto;

    // Relacion
    // Un departamento puede tener varias instancias de Empleado, ya que en un departamento pueden trabajar muchos empleados
    @OneToMany(mappedBy = "departamento")
    private List<Empleado> empleados;

}
