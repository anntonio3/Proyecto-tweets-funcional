package com.pf.service;

import com.pf.model.Tweet;
import com.pf.report.ReportGenerator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TextTransformService {

    public static List<Tweet> transformarTweets(List<Tweet> tweets,
                                                    Function<Tweet, Tweet> transformacion) {
            if (tweets == null || transformacion == null) {
                throw new IllegalArgumentException("tweets y transformacion no pueden ser null");
            }

            return tweets.stream()
                    .filter(Objects::nonNull)
                    .map(transformacion)            // aplica la transformación (muta y devuelve el mismo objeto)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
    }


    public void procesarTweets(List<Tweet> tweets,
                               Function<Tweet, Tweet> transformacion,
                               Consumer<Tweet> accionFinal) {

        if (tweets == null || transformacion == null || accionFinal == null) return;

        for (Tweet t : tweets) {
            Tweet transformado = transformacion.apply(t);
            accionFinal.accept(transformado);              // 2. Consumer (acción final)
        }
    }

    AtomicInteger contador = new AtomicInteger(0);
    // Consumer para imprimir los primeros 5 tweets
    public Consumer<Tweet> imprimirPrimeros5 = tweet -> {
        if (contador.getAndIncrement() < 5) {
            System.out.println(tweet);
        }
    };




}

