package es.etg.daw.dawes.sinessa.corto.application.service;

import org.springframework.stereotype.Service;

import es.etg.daw.dawes.sinessa.corto.application.usecase.DeleteCortoUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class DeleteCortoService {

    private final DeleteCortoUseCase deleteCortoUseCase;

    public void delete(int id) {
        deleteCortoUseCase.delete(id);
    }
}
