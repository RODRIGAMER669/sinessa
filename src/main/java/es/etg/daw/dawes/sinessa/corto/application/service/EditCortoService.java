package es.etg.daw.dawes.sinessa.corto.application.service;

import org.springframework.stereotype.Service;

import es.etg.daw.dawes.sinessa.corto.application.command.EditCortoCommand;
import es.etg.daw.dawes.sinessa.corto.application.usecase.EditCortoUseCase;
import es.etg.daw.dawes.sinessa.corto.application.usecase.EditCortosUseCase;
import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class EditCortoService {

    private final EditCortoUseCase editCortoUseCase;

    public Corto update(EditCortoCommand command) {
        return editCortoUseCase.update(command);
    }
}