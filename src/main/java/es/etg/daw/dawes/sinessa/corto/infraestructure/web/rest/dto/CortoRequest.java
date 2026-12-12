package es.etg.daw.dawes.sinessa.corto.infraestructure.web.rest.dto;

import java.time.LocalDate;

import org.hibernate.validator.constraints.URL;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CortoRequest(
    
    @NotBlank (message = "{corto.valid.titulo.no_vacio}")
    String titulo, 
    
    @URL(message = "{corto.valid.imagen.url}")
    String imagen, 
    
    @NotBlank (message = "{corto.valid.detalles.no_vacio}")
    String detalles,

    @NotBlank (message = "{corto.valid.sinopsis.no_vacio}")
    String sinopsis, 
    
    @NotBlank (message = "{corto.valid.genero.no_vacio}")
    String genero, 
    
    @Positive (message = "{corto.valid.duracion.positiva}")
    @NotNull (message = "{corto.valid.duracion.no_vacio}")
    Integer duracion, 
    
    @NotNull(message = "{corto.valid.fecha.no_vacia}")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    LocalDate fechaEstreno) {

}