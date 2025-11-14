package com.display.smartech_app;

public class Chamado {
    private String titulo;
    private String prioridade;

    public Chamado(String titulo, String prioridade) {
        this.titulo = titulo;
        this.prioridade = prioridade;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPrioridade() {
        return prioridade;
    }
}
