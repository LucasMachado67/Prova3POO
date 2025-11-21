package com.example.atividade2.exceptions;

public class ArgumentoNaoEhArquivoException extends IllegalArgumentException{
    public ArgumentoNaoEhArquivoException(String arquivo){
        super("O nome informado não é um arquivo" + arquivo);
    }
}
