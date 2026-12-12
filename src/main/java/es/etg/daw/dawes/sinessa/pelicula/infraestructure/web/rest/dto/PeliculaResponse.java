package es.etg.daw.dawes.sinessa.pelicula.infraestructure.web.rest.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
    name = "PeliculaResponse",
    description = "Representación de una película del catálogo"
)
public record PeliculaResponse(

    @Schema(description = "Identificador único de la película", example = "1")
    int id,

    @Schema(description = "Título de la película", example = "Alien")
    String titulo,

    @Schema(description = "URL de la imagen de la película", example = "https://example.com/alien.png", nullable = true)
    String imagen,

    @Schema(description = "Detalles de la película", example = "Dirigida por Ridley Scott")
    String detalles,

    @Schema(description = "Sinopsis de la película", example = "En el espacio nadie puede oír tus gritos")
    String sinopsis,

    @Schema(description = "Género de la película", example = "Terror")
    String genero,

    @Schema(description = "Duración en minutos", example = "117")
    int duracion,

    @Schema(description = "Fecha de estreno (yyyy-MM-dd)", example = "1979-05-25", type = "string", format = "date")
    LocalDate fechaEstreno,

    @Schema(description = "Fecha de alta en el catálogo (yyyy-MM-dd)", example = "2026-12-12", type = "string", format = "date")
    LocalDate fechaCreacion) {

}