package es.etg.daw.dawes.sinessa.corto.domain.repository;

import java.util.Optional;

import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;


public interface CortoRepository extends CRUDRepository<Corto, Integer> {
    public Optional<Corto> getByName(String name);
}