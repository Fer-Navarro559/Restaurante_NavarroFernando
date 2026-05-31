package com.example.demo.repositories;

import com.example.demo.entities.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    Optional<Empleado> findByCedula(String cedula);

    List<Empleado> findByNombreContainingIgnoreCase(String nombre);

    List<Empleado> findByFechaVinculacion(LocalDate fechaVinculacion);
}
