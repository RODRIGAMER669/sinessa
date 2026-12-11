package es.etg.daw.dawes.sinessa.corto.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import es.etg.daw.dawes.sinessa.corto.application.usecase.FindCortoUseCase;
import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class FindCortoService {
    private final FindCortoUseCase findCortoUseCase;

    public List<Corto> findAll() {
        return findCortoUseCase.findAll();
    }
}
