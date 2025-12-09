package com.pf.service;

import com.pf.model.Tweet;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class TweetLoader {

    public Supplier<List<Tweet>> crearLectorTweets(String rutaArchivo) {

        return () -> {
            try {
                return Files.lines(Paths.get(rutaArchivo))
                        .map(linea -> linea.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)"))
                        .filter(campos -> campos.length >= 4)
                        .map(campos -> {

                            int id = Integer.parseInt(campos[0].trim());
                            String entidad = campos[1].trim();
                            String sentimiento = campos[2].trim();

                            String texto = campos[3].trim()
                                    .replaceAll("^\"|\"$", "");

                            return new Tweet(id, entidad, sentimiento, texto);
                        })
                        .collect(Collectors.toList());

            } catch (IOException e) {
                throw new RuntimeException("Error al leer archivo: " + rutaArchivo, e);
            }
        };
    }
}

