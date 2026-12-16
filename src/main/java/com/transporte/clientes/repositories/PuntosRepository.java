package com.transporte.clientes.repositories;

import com.transporte.clientes.entities.Puntos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PuntosRepository extends JpaRepository<Puntos, Integer> {
    // Último movimiento activo del cliente: su columna `puntos` guarda el saldo acumulado.
    Optional<Puntos> findTopByClienteIdAndEstatusOrderByIdDesc(Integer clienteId, int estatus);
}
