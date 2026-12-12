package es.etg.daw.dawes.sinessa.corto.infraestructure.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import es.etg.daw.dawes.sinessa.corto.application.command.CreateCortoCommand;
import es.etg.daw.dawes.sinessa.corto.application.command.EditCortoCommand;
import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;
import es.etg.daw.dawes.sinessa.corto.infraestructure.web.rest.dto.CortoRequest;
import es.etg.daw.dawes.sinessa.corto.infraestructure.web.rest.dto.CortoResponse;



@Mapper(componentModel = "spring")
public interface CortoMapper {

    CreateCortoCommand toCommand(CortoRequest request);

    CortoResponse toResponse(Corto corto);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "request.imagen", target = "imagen")
    @Mapping(source = "request.sinopsis", target = "sinopsis")
    @Mapping(source = "request.duracion", target = "duracion")
    EditCortoCommand toCommand(int id, CortoRequest request);
}