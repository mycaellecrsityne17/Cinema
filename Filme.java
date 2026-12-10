package com.cinepipoca.model;

public class Filme {
    private String titulo;
    private String imagem;
    private String genero;
    private String classificacao;

    public Filme(String titulo, String imagem, String genero, String classificacao) {
        this.titulo = titulo;
        this.imagem = imagem;
        this.genero = genero;
        this.classificacao = classificacao;
    }

    public String getTitulo() { return titulo; }
    public String getImagem() { return imagem; }
    public String getGenero() { return genero; }
    public String getClassificacao() { return classificacao; }
}