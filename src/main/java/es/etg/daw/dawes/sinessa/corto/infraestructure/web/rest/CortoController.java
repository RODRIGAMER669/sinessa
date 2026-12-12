package es.etg.daw.dawes.sinessa.corto.infraestructure.web.rest;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import es.etg.daw.dawes.sinessa.corto.application.command.CreateCortoCommand;
import es.etg.daw.dawes.sinessa.corto.application.command.EditCortoCommand;
import es.etg.daw.dawes.sinessa.corto.application.service.CreateCortoService;
import es.etg.daw.dawes.sinessa.corto.application.service.DeleteCortoService;
import es.etg.daw.dawes.sinessa.corto.application.service.EditCortoService;
import es.etg.daw.dawes.sinessa.corto.application.service.FindCortoService;
import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;
import es.etg.daw.dawes.sinessa.corto.infraestructure.web.mapper.CortoMapper;
import es.etg.daw.dawes.sinessa.corto.infraestructure.web.rest.dto.CortoRequest;
import es.etg.daw.dawes.sinessa.corto.infraestructure.web.rest.dto.CortoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ProblemDetail;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/cortos")
@RequiredArgsConstructor
@Tag(name = "Cortos", description = "Endpoints para consultar, registrar, actualizar y eliminar cortometrajes")
public class CortoController {

    private final CreateCortoService createCortoService;
    private final FindCortoService findCortoService;
    private final DeleteCortoService deleteCortoService;
    private final EditCortoService editCortoService;
    private final CortoMapper cortoMapper;

    @Operation(summary = "Listar todos los cortos", description = "Devuelve el listado completo de cortometrajes.")
    @ApiResponse(responseCode = "200", description = "Listado de cortos")
    @GetMapping
    public ResponseEntity<List<CortoResponse>> allCortos() {
        List<CortoResponse> cortos = findCortoService.findAll()
                .stream()
                .map(cortoMapper::toResponse)
                .toList();

        return ResponseEntity.ok(cortos);

    }

    @Operation(summary = "Crear un corto", description = "Registra un nuevo cortometraje.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Corto creado correctamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PostMapping
    public ResponseEntity<CortoResponse> createCorto(
            @Valid @RequestBody CortoRequest request) {
        CreateCortoCommand comando = cortoMapper.toCommand(request);
        Corto corto = createCortoService.createCorto(comando);
        CortoResponse response = cortoMapper.toResponse(corto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(corto.getId())
                .toUri();

        return ResponseEntity.created(location).body(response);

    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un corto existente", description = "Modifica imagen, sinopsis y duración del corto indicado por su ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Corto actualizado correctamente"),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos", content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class))),
        @ApiResponse(responseCode = "500", description = "Error interno: el corto no existe", content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    })
    public ResponseEntity<CortoResponse> editCorto(
        @PathVariable int id, 
        @Valid @RequestBody CortoRequest cortoRequest) {
        EditCortoCommand comando = cortoMapper.toCommand(id, cortoRequest);
        Corto corto = editCortoService.update(comando);
        return ResponseEntity.ok(cortoMapper.toResponse(corto));
    }

    @Operation(summary = "Eliminar un corto", description = "Elimina el corto indicado por su ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Corto eliminado correctamente"),
        @ApiResponse(responseCode = "500", description = "Error interno: el corto no existe", content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCorto(@PathVariable int id) {
        deleteCortoService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
