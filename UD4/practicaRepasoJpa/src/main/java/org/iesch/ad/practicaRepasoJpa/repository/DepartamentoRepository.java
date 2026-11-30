package org.iesch.ad.practicaRepasoJpa.repository;

import org.iesch.ad.practicaRepasoJpa.models.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartamentoRepository extends JpaRepository<Departamento,Long> {

}
