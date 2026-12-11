package es.etg.daw.dawes.sinessa.pelicula.infraestructure.web.rest.controller;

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

import es.etg.daw.dawes.sinessa.pelicula.application.command.CreatePeliculaCommand;
import es.etg.daw.dawes.sinessa.pelicula.application.command.EditPeliculaCommand;
import es.etg.daw.dawes.sinessa.pelicula.application.service.CreatePeliculaService;
import es.etg.daw.dawes.sinessa.pelicula.application.service.DeletePeliculaService;
import es.etg.daw.dawes.sinessa.pelicula.application.service.EditPeliculaService;
import es.etg.daw.dawes.sinessa.pelicula.application.service.FindPeliculaService;
import es.etg.daw.dawes.sinessa.pelicula.domain.model.Pelicula;
import es.etg.daw.dawes.sinessa.pelicula.infraestructure.web.mapper.PeliculaMapper;
import es.etg.daw.dawes.sinessa.pelicula.infraestructure.web.rest.dto.PeliculaRequest;
import es.etg.daw.dawes.sinessa.pelicula.infraestructure.web.rest.dto.PeliculaResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/peliculas")
@RequiredArgsConstructor
public class PeliculaController {

    private final CreatePeliculaService createPeliculaService;
    private final FindPeliculaService findPeliculaService;
    private final DeletePeliculaService deletePeliculaService;
    private final EditPeliculaService editPeliculaService;
    private final PeliculaMapper peliculaMapper;

    
    @GetMapping
    public ResponseEntity<List<PeliculaResponse>> allPeliculas() {
        List<PeliculaResponse> peliculas = findPeliculaService.findAll()
                .stream()
                .map(peliculaMapper::toResponse)
                .toList();

        return ResponseEntity.ok(peliculas);
    }

    @PostMapping
    public ResponseEntity<PeliculaResponse> createPelicula(
        @Valid @RequestBody PeliculaRequest request) {

        CreatePeliculaCommand comando = peliculaMapper.toCommand(request);
        Pelicula pelicula = createPeliculaService.createPelicula(comando);
        PeliculaResponse response = peliculaMapper.toResponse(pelicula);
        
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(pelicula.getId())
            .toUri();

        return ResponseEntity.created(location).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeliculaResponse> editPelicula(
        @PathVariable int id, 
        @RequestBody PeliculaRequest peliculaRequest) {

        EditPeliculaCommand comando = peliculaMapper.toCommand(id, peliculaRequest);
        Pelicula pelicula = editPeliculaService.update(comando);
        return ResponseEntity.ok(peliculaMapper.toResponse(pelicula));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePelicula(@PathVariable int id) {
        deletePeliculaService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
