package br.com.catolica.biblioteca.model;

import br.com.catolica.biblioteca.contracts.IBiblioteca;
import br.com.catolica.biblioteca.enums.EnumDisponibilidadeLivro;
import br.com.catolica.biblioteca.exceptions.ValorNuloException;

public class Biblioteca implements IBiblioteca {
    private Livro[] acervo;
    private int quantidadeDeLivrosInseridos;
    private Livro[] emprestimos;
    private int quandidadeDeEmprestimosRealizados;
    private Livro[] reservas;
    private int quantidadeReservasRealizadas;


    public Biblioteca(int limiteLivros, int limiteEmprestimos, int limiteReservas ) {
        this.acervo = new Livro[limiteLivros];
        this.emprestimos = new Livro[limiteEmprestimos];
        this.reservas = new Livro[limiteReservas];
    }

    @Override
    public Livro buscarLivroPorCodigo(String codigoLivro) {
        for (int i = 0; i < this.acervo.length; i++) {
            if (this.acervo[i].getCodigo().equals(codigoLivro)){
                return this.acervo[i];
            }
        } return null;
    }

    @Override
    public boolean inserir(Livro livro) {
        for (int i = 0; i < this.acervo.length; i++) {
            if (this.acervo[i] == null){
                this.acervo[i] = livro;
                this.quantidadeDeLivrosInseridos++;
                return true;
            }
        }return false;
    }

    @Override
    public boolean removerLivroPorCodigo(String codigoLivro) {
        for (int i = 0; i < this.acervo.length; i++) {
            if (this.acervo[i].getCodigo().equals(codigoLivro)){
                this.acervo[i] = null;
                this.quantidadeDeLivrosInseridos--;
                return true;
            }
        } return false;
    }

    @Override
    public boolean emprestar(String codigoLivro) {
        return false;
    }

    @Override
    public boolean devolver(String codigoLivro) {
        return false;
    }

    @Override
    public boolean reservar(String codigoLivro) {
        return false;
    }

    @Override
    public EnumDisponibilidadeLivro verificarDisponibilidade(String codigoLivro) {
        return null;
    }

    public int getQuantidadeDeLivrosInseridos() {
        return quantidadeDeLivrosInseridos;
    }
}
