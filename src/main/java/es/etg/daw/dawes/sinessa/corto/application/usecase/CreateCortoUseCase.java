package es.etg.daw.dawes.sinessa.corto.application.usecase;

import java.time.LocalDate;

import es.etg.daw.dawes.sinessa.corto.application.command.CreateCortoCommand;
import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;
import es.etg.daw.dawes.sinessa.corto.domain.repository.CortoRepository;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CreateCortoUseCase {

    public CortoRepository cortoRepository;

    public Corto create(CreateCortoCommand comando) {

        Corto corto = Corto.builder()
                .titulo(comando.titulo())
                .imagen(comando.imagen())
                .detalles(comando.detalles())
                .sinopsis(comando.sinopsis())
                .genero(comando.genero())
                .duracion(comando.duracion())
                .fechaCreacion(LocalDate.now()).build();

        return cortoRepository.save(corto);
    }
}
