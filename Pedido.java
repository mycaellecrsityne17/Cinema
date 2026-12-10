package com.cinepipoca.model;

import java.util.List;

public class Pedido {
    private String codigo;
    private Filme filme;
    private List<String> assentos;
    private int quantidadeItens;
    private double totalTaxa;
    private double totalGeral;
    private String metodoPagamento;

    public Pedido(String codigo, Filme filme, List<String> assentos, double precoIngresso, double taxaPorIngresso) {
        this.codigo = codigo;
        this.filme = filme;
        this.assentos = assentos;
        this.quantidadeItens = assentos.size();
        this.totalTaxa = this.quantidadeItens * taxaPorIngresso;
        this.totalGeral = (this.quantidadeItens * precoIngresso) + this.totalTaxa;
    }

    public String getCodigo() { return codigo; }
    public Filme getFilme() { return filme; }
    public List<String> getAssentos() { return assentos; }
    public String getAssentosFormatados() { return String.join(", ", assentos); }
    public int getQuantidadeItens() { return quantidadeItens; }
    public double getTotalTaxa() { return totalTaxa; }
    public double getTotalGeral() { return totalGeral; }
    public String getMetodoPagamento() { return metodoPagamento; }
    public void setMetodoPagamento(String metodoPagamento) { this.metodoPagamento = metodoPagamento; }
}