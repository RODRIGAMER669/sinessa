package es.etg.daw.dawes.sinessa.corto.infraestructure.web.rest.dto;

import java.time.LocalDate;

public record CortoResponse(int id, String titulo, String imagen, String detalles,
                String sinopsis, String genero, int duracion, LocalDate fechaCreacion) {

}