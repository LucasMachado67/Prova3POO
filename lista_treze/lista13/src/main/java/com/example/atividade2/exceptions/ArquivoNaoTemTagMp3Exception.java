package com.example.atividade2.exceptions;

public class ArquivoNaoTemTagMp3Exception extends IllegalArgumentException{

    public ArquivoNaoTemTagMp3Exception(String arquivo){
        super("Arquivo não contem a tag #MP3" + arquivo);
    }
}
