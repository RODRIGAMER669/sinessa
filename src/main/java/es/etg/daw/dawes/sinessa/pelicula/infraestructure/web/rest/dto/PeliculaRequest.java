package es.etg.daw.dawes.sinessa.pelicula.infraestructure.web.rest.dto;

import java.time.LocalDate;

import org.hibernate.validator.constraints.URL;
import org.springframework.format.annotation.DateTimeFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(
    name = "PeliculaRequest",
    description = "Datos necesarios para crear una película en el catálogo"
)
public record PeliculaRequest(
    
    @Schema(
        description = "Título de la película. No puede estar vacío.",
        example = "Alien",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank (message = "{pelicula.valid.titulo.no_vacio}")
    String titulo, 
    
    @Schema(
        description = "URL de la imagen de la película (opcional).",
        example = "https://example.com/alien.png",
        nullable = true,
        requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @URL(message = "{pelicula.valid.imagen.url}")
    String imagen, 
    
    @Schema(
        description = "Detalles de la película (dirección, reparto...). No pueden estar vacíos.",
        example = "Dirigida por Ridley Scott",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank (message = "{pelicula.valid.detalles.no_vacio}")
    String detalles,

    @Schema(
        description = "Sinopsis de la película. No puede estar vacía.",
        example = "En el espacio nadie puede oír tus gritos",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank (message = "{pelicula.valid.sinopsis.no_vacio}")
    String sinopsis, 
    
    @Schema(
        description = "Género de la película. No puede estar vacío.",
        example = "Terror",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank (message = "{pelicula.valid.genero.no_vacio}")
    String genero, 
    
    @Schema(
        description = "Duración en minutos. Debe ser mayor que 0.",
        example = "117",
        minimum = "1",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Positive (message = "{pelicula.valid.duracion.positiva}")
    @NotNull (message = "{pelicula.valid.duracion.no_vacio}")
    Integer duracion, 
    
     @Schema(
        description = "Fecha de estreno en formato yyyy-MM-dd.",
        example = "1979-05-25",
        type = "string",
        format = "date",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "{pelicula.valid.fecha.no_vacia}")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    LocalDate fechaEstreno) {

}