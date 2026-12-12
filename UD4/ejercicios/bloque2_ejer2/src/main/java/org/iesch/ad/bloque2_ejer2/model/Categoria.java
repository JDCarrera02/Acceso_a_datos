package org.iesch.ad.bloque2_ejer2.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nombre;

    @OneToMany(mappedBy = "categoria")
    private List<Libro> libros = new ArrayList<>();


    public void addLibro(Libro libro){
        libros.add(libro);
    }

    public void deleteLibro(Libro libro){
        libros.remove(libro);
    }
}
