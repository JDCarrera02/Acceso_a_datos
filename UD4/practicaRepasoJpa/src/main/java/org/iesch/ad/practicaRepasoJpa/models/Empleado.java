package org.iesch.ad.practicaRepasoJpa.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre, apellidos;

    @Column(nullable = false)
    private Integer edad;

    @Column(nullable = false)
    private Double salario;

    @Column(unique = true)
    private String email;
    private LocalDate fechaContratacion;

    // Relacion
    // Un empleado pertenece a un departamento
    @ManyToOne(optional = false)
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;

    /*
    Unidireccionalidad:
    Un empleado conoce su departamento, pero un departamento no conoce sus empleados
    esto quiere decir que, en Departamento eliminamos la lista junto con el OneToMany
    ya que unicamente desde empleado podremos acceder a información de su departamento, pero en Departamento
    no podremos acceder a sus empleados, la relación quedaría así:

    Departamento (con sus getter y setter, constraints y nullables)...
    eliminamos esto:

    @OneToMany(mappedBy = "departamento")
    private List<Empleado> empleados;

     */
}
