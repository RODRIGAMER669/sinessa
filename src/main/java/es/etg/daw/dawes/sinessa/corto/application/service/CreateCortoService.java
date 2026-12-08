package es.etg.daw.dawes.sinessa.corto.application.service;

import org.springframework.stereotype.Service;

import es.etg.daw.dawes.sinessa.corto.application.command.CreateCortoCommand;
import es.etg.daw.dawes.sinessa.corto.application.usecase.CreateCortoUseCase;
import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class CreateCortoService {

    private final CreateCortoUseCase createCortoUseCase;

    public Corto createPelicula(CreateCortoCommand comando) {
        Corto pelicula = createCortoUseCase.create(comando);
        return pelicula;
    }
}
