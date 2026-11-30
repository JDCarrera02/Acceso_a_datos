package org.iesch.ad.practicaRepasoJpa.repository;

import org.iesch.ad.practicaRepasoJpa.models.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado,Long> {

    // Buscar empleados mayores a una edad pasada por parámetro (X)
    List<Empleado> findByEdadGreaterThan(Integer edad);

    // Buscar empleados de un departamento por ID
    List<Empleado>findByDepartamentoId(Long departamentoId);

    // Buscar empleados con salario superior a X cantidad
    List<Empleado>findBySalarioGreaterThan(Double salario);

    // Buscar empleados por nombre
    List<Empleado>findByNombreIgnoreCase(String nombre);

    // Buscar empleados cuyo nombre contenga un texto
    List<Empleado>findByNombreIgnoreCaseContaining(String texto);

    // Buscar empleados con edad entre dos valores
    List<Empleado>findByEdadBetween(Integer edad1, Integer edad2);

    // Buscar empleados por email
    Optional<Empleado> findByEmailIgnoreCase(String email);

    // Mostrar empleado ordenador por salario descendente
    List<Empleado> findAllByOrderBySalarioDesc();

    // Contar empleados por departamento
    long countByDepartamentoId(Long id);

    // Comprobar si existe un email
    boolean existsByEmail(String email);

    // Buscar empleados cuyo nombre contenga un texto, ignorando mayusculas y minusculas, que tengan mas de 30 años
    Optional<Empleado> findByNombreContainingIgnoreCaseAndEdadGreaterThan(String texto, Integer edad);

    /*
    ============================================
    Apartado con @Query
    ============================================

    Estructura basica de un @Query:

    @Query("SELECT e FROM Empleado e WHERE e.edad > :edad")
    List<Empleado> buscarEmpleadosMayores(
        @Param("edad") Integer edad
    );

    "SELECT e " = Indica qué queremos recuperar
    "FROM Empleado e" = Indica la entidad sobre la que se consulta. 'e' es un alias

    "WHERE e.edad :edad" = La condicion. Compara el atributo con un parámetro.

    "@param("edad")" Relaciona el parámetro Java con :edad de la consulta

    IMPORTANTE: JPQL trabaja con el nombre de la entidad y sus atributos, no con los nombres de las tablas y columnas.
    */

    // Recuperar Registros (Todos los empleados)
    @Query("SELECT e FROM Empleado e")
    List<Empleado> obtenerTodos();

    // Estableciendo condiciones: Recuperar empleados que cumplen una condición, en este caso, que sean mayores a una edad específica
    @Query("SELECT e FROM Empleado e WHERE e.edad > :edad")
    List<Empleado> buscarMayoresDe(
            @Param("edad") Integer edad
    );

    // Combinando condiciones:
    // En este caso estamos comparando que un empleado supere una edad determinada y que su salario sea mayor a otro X
    @Query("""
        SELECT e FROM Empleado e
        WHERE e.edad > :edad
        AND e.salario > :salario""")
    List<Empleado> buscarEmpleados(
            @Param("edad") Integer edad,
            @Param("salario") Double salario
    );

    // Operador OR = una condición u otra:
    // En esto es sencillo, es lo mismo de arriba pero basta con que una de las dos condiciones se cumpla
    @Query("""
    SELECT e FROM Empleado e
    WHERE e.edad < :edad
    OR e.salario > :salario
    """)
    List<Empleado> buscarEmpleados2(
            @Param("edad") Integer edad,
            @Param("salario") Double salario
    );

    // Operador LIKE = si una cadena contiene un texto especifico
    // En este caso estamos comparando los nombres de los empleados que contengan un texto X
    @Query("""
    SELECT e FROM Empleado e
    WHERE e.nombre LIKE %:nombre%""")
    List<Empleado> buscarPorNombre(
            @Param("nombre") String nombre
    );

    // ORDER BY: Ordenar resultados
    // En este caso ordenamos los empleados de manera descendente de acuerdo a su salario
    @Query("""
    SELECT e FROM Empleado e
    ORDER BY e.salario DESC""")
    List<Empleado> ordenarPorSalario();

    // COUNT: Contar registros
    // En este caso estamos contando los empleados que tiene un departamento (departamento_id)
    @Query("""
    SELECT COUNT(e) FROM Empleado e
    WHERE e.departamento.id = :id""")
    long contarEmpleadosDepartamento(
            @Param("id") Long id
    );

    // JOIN: Consultar relaciones
    // Recuperar los empleados que trabajan en un departamento determinado
    @Query("""
    SELECT e FROM Empleado e
    JOIN e.departamento d
    WHERE d.nombre = :nombre""")
    List<Empleado> buscarPorNombreDepartamento(
            @Param("nombre") String nombre
    );

    // Unimos la entidad Departamento a través de e.departamento y se le asigna un alias 'd'
    // Luego, en la cláusula WHERE se le indica el atributo de la entindad recuperada "Departamento.nombre"
    // Y se compara con el parámetro que se le pasa ':nombre'

}
