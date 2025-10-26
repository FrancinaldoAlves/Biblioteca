package br.com.catolica.biblioteca.main;

import br.com.catolica.biblioteca.enums.EnumDisponibilidadeLivro;
import br.com.catolica.biblioteca.model.Biblioteca;
import br.com.catolica.biblioteca.model.Livro;

public class Main {
    public static void main(String[] args) {

        Biblioteca novaBiblioteca = new Biblioteca(5, 5, 5 );
        Livro livro1 = new Livro("23","chapeu vermelho", EnumDisponibilidadeLivro.DISPONIVEL);
        Livro livro2 = new Livro("25","rapunzel", EnumDisponibilidadeLivro.DISPONIVEL);
        novaBiblioteca.inserir(livro1);
        novaBiblioteca.inserir(livro2);
        novaBiblioteca.removerLivroPorCodigo("25");
        System.out.println(novaBiblioteca.getQuantidadeDeLivrosInseridos());



    }
}
