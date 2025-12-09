package com.pf.report;

import com.pf.model.Tweet;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ReportGenerator {

    public void guardarTweetsLimpios(List<Tweet> tweets, String rutaSalida) {
        if (tweets == null) return;

        Path path = Path.of(rutaSalida);

        try (BufferedWriter writer = Files.newBufferedWriter(path)) {

            for (Tweet t : tweets) {
                if (t == null) continue;

                writer.write(
                        t.getIdTweet() + " | " +
                                t.getEntidad() + " | " +
                                t.getSentimiento() + " | " +
                                t.getTexto()
                );
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error al escribir tweets limpios: " + e.getMessage());
        }
    }


    public void guardarResumenEstadisticas(String resumen, String rutaSalida) {

        if (resumen == null) return;

        Path path = Path.of(rutaSalida);

        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writer.write(resumen);
        } catch (IOException e) {
            System.out.println("Error al escribir el resumen de estadísticas: " + e.getMessage());
        }
    }
}

