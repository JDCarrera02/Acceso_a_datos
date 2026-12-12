package org.iesch.ad.bloque2_ejer2.repository;


import org.iesch.ad.bloque2_ejer2.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria,Long> {

    Optional<Categoria>findByNombre(String nombre);

    Optional<Categoria>findById(Long id);
}
