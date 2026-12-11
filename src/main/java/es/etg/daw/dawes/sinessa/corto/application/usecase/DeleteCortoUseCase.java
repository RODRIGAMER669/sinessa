package es.etg.daw.dawes.sinessa.corto.application.usecase;

import es.etg.daw.dawes.sinessa.corto.domain.repository.CortoRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class DeleteCortoUseCase {

    private final CortoRepository cortoRepository;
    private final FindCortoByIdUseCase findCortoByIdUseCase;

    public void delete(int id) {
        findCortoByIdUseCase.findById(id);
        cortoRepository.deleteById(id);
    }
}
