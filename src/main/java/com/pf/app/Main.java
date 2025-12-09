package com.pf.app;

import com.pf.model.Tweet;
import com.pf.report.ReportGenerator;
import com.pf.service.TextTransformService;
import com.pf.service.TweetAnalyticsService;
import com.pf.service.TweetLoader;
import com.pf.service.TweetsTransform;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {

        String rutaCSV = "data/twitters.csv";
        String rutaTweetsLimpios = "output/tweets_limpios.txt";
        String rutaEstadisticas = "output/resumen_estadisticas.txt";

        //Instancias de servicios
        TweetLoader loader = new TweetLoader();
        TextTransformService transformService = new TextTransformService();
        TweetAnalyticsService analyticsService = new TweetAnalyticsService();
        ReportGenerator reportGenerator = new ReportGenerator();

        //Supplier: cargar datos desde CSV
        Supplier<List<Tweet>> lectorTweets =
                loader.crearLectorTweets(rutaCSV);

        //Pipeline principal

        Runnable pipelinePrincipal = () -> {

            System.out.println("=== Iniciando pipeline principal ===");

            // Cargar tweets
            List<Tweet> originales = lectorTweets.get();
            System.out.println("Tweets cargados: " + originales.size());

            // Transformar tweets (limpieza)
            List<Tweet> limpios = transformService.transformarTweets(
                    originales,
                    TweetsTransform.CLEAN_TEXT
            );
            System.out.println("Tweets transformados.");

            // Procesar tweets, imprimir los primeros 5 tw
            transformService.procesarTweets(
                    originales,
                    TweetsTransform.CLEAN_TEXT,
                    transformService.imprimirPrimeros5
            );


            // Guardar tweets limpios → output/tweets_limpios.txt
            reportGenerator.guardarTweetsLimpios(
                    limpios,
                    rutaTweetsLimpios
            );

            // Calcular estadísticas
            double promedioPositivos =
                    analyticsService.calcularPromedioLongitud(limpios, "positive");

            Map<String, Long> conteo =
                    analyticsService.contarTweetsPorSentimiento(limpios);

            // Construir resumen
            StringBuilder sb = new StringBuilder();
            sb.append("Resumen de Estadísticas\n");
            sb.append("Promedio longitud (positive): ").append(promedioPositivos).append("\n\n");
            sb.append("Tweets por sentimiento:\n");
            conteo.forEach((sent, cant) ->
                    sb.append(sent).append(": ").append(cant).append("\n")
            );

            // Guardar archivo de estadísticas
            reportGenerator.guardarResumenEstadisticas(
                    sb.toString(),
                    rutaEstadisticas
            );

            System.out.println("Pipeline completado correctamente.");
        };

        // Ejecutar el pipeline principal
        pipelinePrincipal.run();
    }

}
