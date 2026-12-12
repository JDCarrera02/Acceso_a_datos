package org.iesch.ad.bloque2_ejer2.repository;


import org.iesch.ad.bloque2_ejer2.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findAll(Long id);

    List<Libro> findByCategoria_id(Long id);

    long countByCategoria_id(Long id);

}
