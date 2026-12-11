package es.etg.daw.dawes.sinessa.corto.application.command;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@AllArgsConstructor
@Accessors(fluent = true)
public class EditCortoCommand {

    private int id;
    private String imagen;
    private String detalles;
    private String sinopsis;
    private int duracion;
}