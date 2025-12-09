package com.pf.model;

public class Tweet {

    private int idTweet;
    private String entidad;
    private String sentimiento;
    private String texto;

    public Tweet() {

    }

    public Tweet(int idTweet, String entidad, String sentimiento, String texto) {
        this.idTweet = idTweet;
        this.entidad = entidad;
        this.sentimiento = sentimiento;
        this.texto = texto;
    }

    public int getIdTweet() {
        return idTweet;
    }

    public String getEntidad() {
        return entidad;
    }

    public String getSentimiento() {
        return sentimiento;
    }

    public String getTexto() {
        return texto;
    }

    public void modificarTexto(String nuevoTexto){
        this.texto = nuevoTexto;
    }


    @Override
    public String toString() {
        return "Tweet{" +
                "idTweet=" + idTweet +
                ", entidad='" + entidad + '\'' +
                ", sentimiento='" + sentimiento + '\'' +
                ", texto='" + texto + '\'' +
                '}';
    }
}
