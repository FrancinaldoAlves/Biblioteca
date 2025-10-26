package br.com.catolica.biblioteca.model;

import br.com.catolica.biblioteca.enums.EnumDisponibilidadeLivro;

public class Livro {
    private String codigo;
    private String titulo;
    private EnumDisponibilidadeLivro disponibilidade;

    public Livro(String codigo, String titulo, EnumDisponibilidadeLivro disponibilidade){
        this.codigo = codigo;
        this.titulo = titulo;
        this.disponibilidade = disponibilidade;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public EnumDisponibilidadeLivro getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(EnumDisponibilidadeLivro disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    @Override
    public String toString() {
        return "livro{" +
                "codigo='" + codigo + '\'' +
                ", titulo='" + titulo + '\'' +
                ", disponibilidade=" + disponibilidade +
                '}';
    }
}
