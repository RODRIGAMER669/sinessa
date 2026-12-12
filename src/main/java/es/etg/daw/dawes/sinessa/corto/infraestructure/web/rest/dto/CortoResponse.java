package es.etg.daw.dawes.sinessa.corto.infraestructure.web.rest.dto;

import java.time.LocalDate;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "CortoResponse", description = "Representación de un cortometraje")
public record CortoResponse(

    @Schema(description = "Identificador único del corto", example = "1")
    int id,

    @Schema(description = "Título del corto", example = "El viaje de Lía")
    String titulo,

    @Schema(description = "URL de la imagen del corto", example = "https://example.com/corto.png", nullable = true)
    String imagen,

    @Schema(description = "Detalles del corto", example = "Dirigido por Ana Ruiz")
    String detalles,

    @Schema(description = "Sinopsis del corto", example = "Una niña cruza el bosque en busca de su faro.")
    String sinopsis,

    @Schema(description = "Género del corto", example = "Drama")
    String genero,

    @Schema(description = "Duración en minutos", example = "12")
    int duracion,

    @Schema(description = "Fecha de alta (yyyy-MM-dd)", example = "2026-12-12", type = "string", format = "date")
    LocalDate fechaCreacion) {

}