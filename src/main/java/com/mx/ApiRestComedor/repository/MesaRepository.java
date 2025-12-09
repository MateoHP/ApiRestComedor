package com.mx.ApiRestComedor.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.mx.ApiRestComedor.entity.Mesas;

public interface MesaRepository extends CrudRepository<Mesas, Integer> {

	public Optional<Mesas> findByNumMesa(Integer numero);
}
