package es.etg.daw.dawes.sinessa.corto.application.usecase;

import java.util.List;

import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;
import es.etg.daw.dawes.sinessa.corto.domain.repository.CortoRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class FindCortoUseCase {

        public CortoRepository cortoRepository;

        public List<Corto> findAll() {

                return cortoRepository.getAll();

        }
}
