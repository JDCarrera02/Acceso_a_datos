package org.iesch.ad.bloque2_ejer2.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo, autor;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private Categoria categoria;

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", categoria=" + categoria.getNombre() +
                '}';
    }
}
