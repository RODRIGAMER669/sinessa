package es.etg.daw.dawes.sinessa.corto.application.usecase;

import es.etg.daw.dawes.sinessa.corto.application.command.EditCortoCommand;
import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;
import es.etg.daw.dawes.sinessa.corto.domain.repository.CortoRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class EditCortoUseCase {

    private final CortoRepository cortoRepository;
    private final FindCortoByIdUseCase findCortoByIdUseCase;

    public Corto update(EditCortoCommand command) {
        Corto corto = findCortoByIdUseCase.findById(command.id());

        corto.setImagen(command.imagen());
        corto.setSinopsis(command.sinopsis());
        corto.setDuracion(command.duracion());

        return cortoRepository.save(corto);
    }
}