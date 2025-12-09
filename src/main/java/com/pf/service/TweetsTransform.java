package com.pf.service;

import com.pf.model.Tweet;

import java.util.function.Function;

public class TweetsTransform {

    // Convierte texto a mayúsculas
    public static final Function<Tweet, Tweet> TO_UPPERCASE = tweet -> {
        if (tweet == null) return null;
        String t = tweet.getTexto();
        tweet.modificarTexto(t.toUpperCase());
        return tweet;
    };

    // Quitar menciones @usuario
    public static final Function<Tweet, Tweet> REMOVE_MENTIONS = tweet -> {
        if (tweet == null) return null;
        String t = tweet.getTexto();
        if (t != null) {
            String nuevo = t.replaceAll("@\\w+", "").trim();
            tweet.modificarTexto(nuevo);
        }
        return tweet;
    };

    // Quitar hashtags #tema
    public static final Function<Tweet, Tweet> REMOVE_HASHTAGS = tweet -> {
        if (tweet == null) return null;
        String t = tweet.getTexto();
        if (t != null) {
            String nuevo = t.replaceAll("#\\w+", "").trim();
            tweet.modificarTexto(nuevo);
        }
        return tweet;
    };

    // Normalizar espacios
    public static final Function<Tweet, Tweet> NORMALIZE_SPACES = tweet -> {
        if (tweet == null) return null;
        String t = tweet.getTexto();
        if (t != null) {
            String nuevo = t.replaceAll("\\s+", " ").trim();
            tweet.modificarTexto(nuevo);
        }
        return tweet;
    };

    // Composición: quitar menciones, quitar hashtags, normalizar espacios y MAYUSCULAS
    public static final Function<Tweet, Tweet> CLEAN_TEXT = REMOVE_MENTIONS
            .andThen(REMOVE_HASHTAGS)
            .andThen(NORMALIZE_SPACES)
            .andThen(TO_UPPERCASE);

}

