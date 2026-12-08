package es.etg.daw.dawes.sinessa.corto.application.usecase;

import java.util.Optional;

import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;
import es.etg.daw.dawes.sinessa.corto.domain.repository.CortoRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class FindCortoByIdUseCase {

    public final CortoRepository cortoRepository;

    public Corto findById(int id) {
        Optional<Corto> opt = cortoRepository.getById(id);

        return opt.get();
    }
}
