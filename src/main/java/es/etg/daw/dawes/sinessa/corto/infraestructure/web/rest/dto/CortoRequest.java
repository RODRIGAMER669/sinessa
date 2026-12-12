package es.etg.daw.dawes.sinessa.corto.infraestructure.web.rest.dto;

import java.time.LocalDate;

import org.hibernate.validator.constraints.URL;
import org.springframework.format.annotation.DateTimeFormat;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(name = "CortoRequest", description = "Datos necesarios para crear un cortometraje")
public record CortoRequest(
    
    @Schema(description = "Título del corto. No puede estar vacío.", example = "El viaje de Lía", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank (message = "{corto.valid.titulo.no_vacio}")
    String titulo, 
    
    @Schema(description = "URL de la imagen del corto (opcional).", example = "https://example.com/corto.png",nullable = true, requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @URL(message = "{corto.valid.imagen.url}")
    String imagen, 
    
    @Schema(description = "Detalles del corto (dirección, reparto...). No pueden estar vacíos.",example = "Dirigido por Ana Ruiz", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank (message = "{corto.valid.detalles.no_vacio}")
    String detalles,

    @Schema(description = "Sinopsis del corto. No puede estar vacía.", example = "Una niña cruza el bosque en busca de su faro.",requiredMode = Schema.RequiredMode.REQUIRED) 
    @NotBlank (message = "{corto.valid.sinopsis.no_vacio}")
    String sinopsis, 
    
    @Schema(description = "Género del corto. No puede estar vacío.", example = "Drama",requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank (message = "{corto.valid.genero.no_vacio}")
    String genero, 
    
     @Schema(description = "Duración en minutos. Debe ser mayor que 0.", example = "12", minimum = "1",requiredMode = Schema.RequiredMode.REQUIRED)
    @Positive (message = "{corto.valid.duracion.positiva}")
    @NotNull (message = "{corto.valid.duracion.no_vacio}")
    Integer duracion, 
    
     @Schema(description = "Fecha de estreno en formato yyyy-MM-dd.", example = "2026-05-25",type = "string", format = "date", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "{corto.valid.fecha.no_vacia}")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    LocalDate fechaEstreno) {

}