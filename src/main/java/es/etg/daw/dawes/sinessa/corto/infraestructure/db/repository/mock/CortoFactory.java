package es.etg.daw.dawes.sinessa.corto.infraestructure.db.repository.mock;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

import es.etg.daw.dawes.sinessa.corto.domain.model.Corto;


public class CortoFactory {

    public static final Map<Integer, Corto> getDemoData() {
        Map<Integer, Corto> datos = new LinkedHashMap<>();

        datos.put(1, new Corto(1, "Corto1", "imagen1", "detalles1", "sinopsis1",
        "genero1", 90, LocalDate.now()));
        datos.put(2, new Corto(2, "Corto2", "imagen2", "detalles2", "sinopsis2",
                "genero2", 100, LocalDate.now()));
        datos.put(3, new Corto(3, "Corto3", "imagen3", "detalles3", "sinopsis3",
                "genero3", 110, LocalDate.now()));

        return datos;
    }
}