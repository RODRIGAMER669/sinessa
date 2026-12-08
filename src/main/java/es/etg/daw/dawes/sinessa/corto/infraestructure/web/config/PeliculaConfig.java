package es.etg.daw.dawes.sinessa.corto.infraestructure.web.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import es.etg.daw.dawes.sinessa.corto.application.service.CreateCortoService;
import es.etg.daw.dawes.sinessa.corto.application.service.DeleteCortoService;
import es.etg.daw.dawes.sinessa.corto.application.service.EditCortoService;
import es.etg.daw.dawes.sinessa.corto.application.service.FindCortoService;
import es.etg.daw.dawes.sinessa.corto.application.usecase.CreateCortoUseCase;
import es.etg.daw.dawes.sinessa.corto.application.usecase.DeleteCortoUseCase;
import es.etg.daw.dawes.sinessa.corto.application.usecase.EditCortoUseCase;
import es.etg.daw.dawes.sinessa.corto.application.usecase.FindCortoByIdUseCase;
import es.etg.daw.dawes.sinessa.corto.application.usecase.FindCortoUseCase;
import es.etg.daw.dawes.sinessa.corto.domain.repository.CortoRepository;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class PeliculaConfig {

    private final CortoRepository cortoRepository;

    @Bean
    public CreateCortoUseCase createCortoUseCase() {
        return new CreateCortoUseCase(cortoRepository);
    }

    @Bean
    public CreateCortoService createCortoService() {
        return new CreateCortoService(createCortoUseCase());
    }

    @Bean
    public FindCortoUseCase findCortoUseCase() {
        return new FindCortoUseCase(cortoRepository);
    }

    @Bean
    public FindCortoService findCortoService() {
        return new FindCortoService(findCortoUseCase());
    }

    @Bean
    public DeleteCortoUseCase deleteCortoUseCase() {
        return new DeleteCortoUseCase(cortoRepository, findCortoByIdUseCase());
    }

    @Bean
    public DeleteCortoService deleteCortoService() {
        return new DeleteCortoService(deleteCortoUseCase());
    }

    @Bean
    public EditCortoUseCase editCortoUseCase() {
        return new EditCortoUseCase(cortoRepository, findCortoByIdUseCase());
    }

    @Bean
    public EditCortoService editCortoService() {
        return new EditCortoService(editCortoUseCase());
    }

    @Bean
    public FindCortoByIdUseCase findCortoByIdUseCase() {
        return new FindCortoByIdUseCase(cortoRepository);
    }

}