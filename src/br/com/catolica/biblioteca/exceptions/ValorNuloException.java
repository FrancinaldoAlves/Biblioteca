package br.com.catolica.biblioteca.exceptions;

public class ValorNuloException extends RuntimeException{
    public ValorNuloException(){
        super("Nao existe nenhum livro cadastrado");
    }

}

