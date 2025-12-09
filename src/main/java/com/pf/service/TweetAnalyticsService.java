package com.pf.service;

import com.pf.model.Tweet;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class TweetAnalyticsService {

    public double calcularPromedioLongitud(List<Tweet> tweets, String sentimiento) {

        if (tweets == null || tweets.isEmpty() || sentimiento == null) {
            return 0.0;
        }

        return tweets.stream()
                .filter(t -> sentimiento.equalsIgnoreCase(t.getSentimiento()))
                .map(Tweet::getTexto)
                .filter(Objects::nonNull)
                .mapToInt(String::length)
                .average()
                .orElse(0.0);
    }

    public Map<String, Long> contarTweetsPorSentimiento(List<Tweet> tweets) {

        if (tweets == null || tweets.isEmpty()) {
            return Collections.emptyMap();
        }

        return tweets.stream()
                .filter(t -> t.getSentimiento() != null)
                .collect(Collectors.groupingBy(
                        Tweet::getSentimiento,
                        Collectors.counting()
                ));
    }


}
