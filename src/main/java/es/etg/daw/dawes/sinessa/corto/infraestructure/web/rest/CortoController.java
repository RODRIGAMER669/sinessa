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

@RestController
@RequestMapping("/api/v1//cortos")
@RequiredArgsConstructor
public class CortoController {

    private final CreateCortoService createCortoService;
    private final FindCortoService findCortoService;
    private final DeleteCortoService deleteCortoService;
    private final EditCortoService editCortoService;
    private final CortoMapper cortoMapper;

    @GetMapping
    public ResponseEntity<List<CortoResponse>> allCortos() {
        List<CortoResponse> cortos = findCortoService.findAll()
                .stream()
                .map(cortoMapper::toResponse)
                .toList();

        return ResponseEntity.ok(cortos);

    }

    @PostMapping
    public ResponseEntity<CortoResponse> createCorto(
            @Valid @RequestBody CortoRequest request) {
        CreateCortoCommand comando = cortoMapper.toCommand(request);
        Corto corto = createCortoService.createCorto(comando);
        CortoResponse response = cortoMapper.toResponse(corto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id")
                .buildAndExpand(corto.getId())
                .toUri();

        return ResponseEntity.created(location).body(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<CortoResponse> editCorto(
        @PathVariable int id, 
        @Valid @RequestBody CortoRequest cortoRequest) {
        EditCortoCommand comando = cortoMapper.toCommand(id, cortoRequest);
        Corto corto = editCortoService.update(comando);
        return ResponseEntity.ok(cortoMapper.toResponse(corto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCorto(@PathVariable int id) {
        deleteCortoService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
