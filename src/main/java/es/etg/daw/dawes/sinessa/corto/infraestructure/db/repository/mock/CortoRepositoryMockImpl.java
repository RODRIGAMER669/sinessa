package es.etg.daw.dawes.sinessa.corto.infraestructure.db.repository.mock;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;
import es.etg.daw.dawes.sinessa.corto.domain.repository.CortoRepository;

@Repository
public class CortoRepositoryMockImpl implements CortoRepository {

    private final Map<Integer, Corto> peliculas = CortoFactory.getDemoData();

    @Override
    public Corto save(Corto t) {
        if (t.getId() == 0)
            t.setId(obtenerSiguienteId());
        peliculas.put(t.getId(), t);

        return t;
    }

    private int obtenerSiguienteId() {
        int ultimo = 0;
        if (!peliculas.isEmpty()) {
            Collection<Corto> lista = peliculas.values();

            for (Corto p : lista) {
                ultimo = p.getId();
            }

        }
        return ultimo + 1;
    }

    @Override
    public List<Corto> getAll() {
        return new ArrayList<>(peliculas.values());
    }

    @Override
    public Optional<Corto> getById(Integer id) {
        return Optional.ofNullable(peliculas.get(id));
    }

    @Override
    public void deleteById(Integer id) {
        peliculas.remove(id);
    }

    @Override
    public Optional<Corto> getByName(String name) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getByName'");
    }

}